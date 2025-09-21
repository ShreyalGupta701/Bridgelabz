import java.util.*;

public class ECommerce{

    private static Scanner sc = new Scanner(System.in);

    static class Product {
        String name;
        String cate;
        double p;
        int stock;

        public Product(String name, String category, double p, int s) {
            this.name = name;
            this.cate = category;
            this.p = p;
            this.stock = s;
        }
    }


    private static void add(List<Product> cata) {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        double p;
        while (true) {
            try {
                System.out.print("Enter price: ");
                p = Double.parseDouble(sc.nextLine());
                if (p < 0) {
                    System.out.println("Price cannot be negative. Try again.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid price.");
            }
        }

        int stock;
        while (true) {
            try {
                System.out.print("Enter stock quantity: ");
                stock = Integer.parseInt(sc.nextLine());
                if (stock < 0 || stock > 1000) { 
                    System.out.println("Stock must be between 0 and 1000.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a valid integer.");
            }
        }

        cata.add(new Product(name, category, p, stock));
        System.out.println("Product added successfully!");
    }

    private static void search(List<Product> catalog, String query) {
        List<Product> r = new ArrayList<>();
        for (Product p : catalog) {
            if (p.name.toLowerCase().contains(query.toLowerCase()) ||
                p.cate.toLowerCase().contains(query.toLowerCase())) {
                r.add(p);
            }
        }

        if (r.isEmpty()) {
            System.out.println("No products found matching '" + query + "'.");
        } else {
            displayP(r);
        }
    }

    // Update stock
    private static void updateS(List<Product> catalog, String pName) {
        for (Product p : catalog) {
            if (p.name.equalsIgnoreCase(pName)) {
                int newS;
                while (true) {
                    try {
                        System.out.print("Enter new stock quantity: ");
                        newS = Integer.parseInt(sc.nextLine());
                        if (newS < 0 || newS> 1000) {
                            System.out.println("Stock must be between 0 and 1000.");
                            continue;
                        }
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input! Enter a valid integer.");
                    }
                }
                p.stock = newS;
                System.out.println("Stock updated successfully!");
                return;
            }
        }
        System.out.println("Product '" + pName + "' not found in catalog.");
    }

    private static void displayP(List<Product> catalog) {
        System.out.println("\n--- Product Catalog ---");
        for (Product p : catalog) {
            System.out.printf("Name: %-20s Category: %-15s Price: %-8.2f Stock: %-3d%n",
                    p.name, p.cate, p.p, p.stock);
        }
    }

    private static void displayProductsSorted(List<Product> catalog, boolean ascending) {
        catalog.sort((p1, p2) -> ascending ?
                Double.compare(p1.p, p2.p) :
                Double.compare(p2.p, p1.p));
        displayP(catalog);
    }

    public static void main(String[] args) {
        List<Product> catalog = new ArrayList<>();
        boolean ex = false;

        while (!ex) {
            System.out.println("\n--- E-Commerce Catalog Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Update Stock");
            System.out.println("4. Display All Products");
            System.out.println("5. Display Products Sorted by Price");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> add(catalog);
                case 2 -> {
                    System.out.print("Enter name or category to search: ");
                    String query = sc.nextLine();
                    search(catalog, query);
                }
                case 3 -> {
                    System.out.print("Enter product name to update stock: ");
                    String productName = sc.nextLine();
                    updateS(catalog, productName);
                }
                case 4 -> displayP(catalog);
                case 5 -> {
                    System.out.print("Sort ascending? (true/false): ");
                    boolean asc = Boolean.parseBoolean(sc.nextLine());
                    displayProductsSorted(catalog, asc);
                }
                case 6 -> {
                    System.out.println("Exiting catalog system. Goodbye!");
                    ex = true;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
