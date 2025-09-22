import java.util.*;

class Product {
    protected String name;
    protected double price;
    protected String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }

    public double applyProductDiscount() {
        return 0; 
    }
}

class PerishableProduct extends Product {
    private int shelfLifeDays;

    public PerishableProduct(String name, double price, String category, int shelfLifeDays) {
        super(name, price, category);
        this.shelfLifeDays = shelfLifeDays;
    }

    @Override
    public double applyProductDiscount() {
        return price * 0.10;
    }
}

class NonPerishableProduct extends Product {
    private String brand;

    public NonPerishableProduct(String name, double price, String category, String brand) {
        super(name, price, category);
        this.brand = brand;
    }

    @Override
    public double applyProductDiscount() {
        return price * 0.05;
    }
}

interface ICheckout {
    void generateBill();
    void applyDiscount(double coupon);
}

class Cart implements ICheckout {
    private List<Product> products = new ArrayList<>();
    private double totalPrice;

    public Cart() {}

    public Cart(List<Product> initialProducts) {
        for (Product p : initialProducts) {
            addProduct(p, 1);
        }
    }

    public void addProduct(Product product, int quantity) {
        for (int i = 0; i < quantity; i++) {
            products.add(product);
        }
        updateTotal(); 
    }

    private void updateTotal() {
        totalPrice = 0;
        for (Product p : products) {
            totalPrice += p.getPrice() - p.applyProductDiscount(); 
        }
    }

    @Override
    public void applyDiscount(double coupon) {
        totalPrice -= coupon;
        if (totalPrice < 0) totalPrice = 0;
    }

    @Override
    public void generateBill() {
        System.out.println("🧾 --- SwiftCart Bill ---");
        Map<String, Integer> counts = new HashMap<>();
        for (Product p : products) {
            counts.put(p.getName(), counts.getOrDefault(p.getName(), 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            System.out.println(entry.getKey() + " x" + entry.getValue());
        }

        System.out.println("Total: $" + totalPrice);
        System.out.println("------------------------");
    }
}

public class swift {
    public static void main(String[] args) {
        Product apple = new PerishableProduct("Apple", 2.0, "Fruits", 7);
        Product rice = new NonPerishableProduct("Rice Bag", 20.0, "Grains", "GoodRice");

        Cart cart = new Cart();
        cart.addProduct(apple, 5);  

        cart.addProduct(rice, 2);   

        cart.applyDiscount(5); //

        cart.generateBill();
    }
}
