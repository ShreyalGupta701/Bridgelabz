interface ID {
    double apply(double price, int quantity);
}

abstract class Book implements ID {
    private String title;
    private String author;
    protected double price; 
    private int stock;

 
    public Book(String title, String author, double price, int stock) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public boolean reduce(int qty) {
        if (qty <= stock) {
            stock -= qty;
            return true;
        }
        return false;
    }

    public int getS() {
        return stock;
    }

    public String getT() {
        return title;
    }

    public double getP() {
        return price;
    }

    @Override
    public double apply(double price, int quantity) {
        return price * quantity; 
    }

    @Override
    public String toString() {
        return title + " by " + author + " | Price: " + price + " | Stock: " + stock;
    }
}

class Ebook extends Book {
    private double disR = 0.10; 

    public Ebook(String title, String author, double price, int stock) {
        super(title, author, price, stock);
    }

    @Override
    public double apply(double price, int quantity) {
        double total = price * quantity;
        return total - (total * disR);
    }
}

class Pribook extends Book {
    private double disRate = 0.05; 

    public Pribook(String title, String author, double price, int stock) {
        super(title, author, price, stock);
    }

    @Override
    public double apply(double price, int quantity) {
        double total = price * quantity;
        return total - (total * disRate);
    }
}

class order {
    private String user;
    private String status; 
    private java.util.Map<Book, Integer> items;

    public order(String user) {
        this.user = user;
        this.status = "CREATED";
        this.items = new java.util.HashMap<>();
    }

    public void add(Book book, int qty) {
        if (book.reduce(qty)) {
            items.put(book, items.getOrDefault(book, 0) + qty);
        } else {
            System.out.println("Not enough stock for: " + book.getT());
        }
    }

    public double total() {
        double total = 0;
        for (Book book : items.keySet()) {
            int qty = items.get(book);
            total += book.apply(book.getP(), qty);
        }
        return total;
    }

    public void update(String newStatus) {
        if (newStatus.equals("CREATED") || newStatus.equals("SHIPPED") || newStatus.equals("DELIVERED")) {
            this.status = newStatus;
        } else {
            System.out.println("Invalid status update!");
        }
    }

    public String get() {
        return status;
    }

    @Override
    public String toString() {
        return "Order for " + user + " | Status: " + status + " | Total: " + total();
    }
}

public class book {
    public static void main(String[] args) {
      
        Book ebook1 = new Ebook("Java Fundamentals", "John Doe", 500, 10);
        Book print1 = new Pribook("Design Patterns", "Gamma", 1000, 5);

      
        order order = new order("Alice");

        order.add(ebook1, 2);  
        order.add(print1, 1);   

        System.out.println("Order Details: " + order);
        System.out.println("Status: " + order.get());

        order.update("SHIPPED");
        System.out.println("Updated Status: " + order.get());
    }
}
