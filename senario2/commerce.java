import java.util.*;

public class commerce {

    private static Scanner sc = new Scanner(System.in);

    static class InvalidOrderException extends Exception {
        public InvalidOrderException(String message) {
            super(message);
        }
    }

    static class Order {
        String pName;
        int quan;
        double p;

        public Order(String pName, int qua, double p) throws InvalidOrderException {
            if (qua < 0) throw new InvalidOrderException("Quantity cannot be negative: " + qua);
            if (p < 0) throw new InvalidOrderException("Price cannot be negative: " + p);

            this.pName = pName;
            this.quan = qua;
            this.p = p;
        }

        public double total() {
            return quan * p;
        }
    }


    private static void summary(double[] tol) {
        System.out.println("\n--- Daily Sales Summary ---");
        for (int i = 0; i < tol.length; i++) {
            System.out.printf("Day %d: $%.2f%n", i + 1, tol[i]);
        }
    }

    private static void pTotal(List<Order> or, String key) {
        double total = 0;
        System.out.println("\n--- Product-wise Sales (" + key + ") ---");
        for (Order o : or) {
            if (o.pName.toLowerCase().contains(key.toLowerCase())) {
                double oTotal = o.total();
                total += oTotal;
                System.out.printf("%-20s Qty: %d Price: %.2f Total: %.2f%n",
                        o.pName, o.quan, o.p, oTotal);
            }
        }
        System.out.printf("Total sales for '%s': $%.2f%n", key, total);
    }

    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();

        System.out.print("Enter number of orders: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nOrder " + (i + 1) + ":");
            System.out.print("Product Name: ");
            String pName = sc.nextLine().trim();

            int quantity;
            while (true) {
                try {
                    System.out.print("Quantity: ");
                    quantity = Integer.parseInt(sc.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter an integer.");
                }
            }

            double price;
            while (true) {
                try {
                    System.out.print("Price: ");
                    price = Double.parseDouble(sc.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter a number.");
                }
            }

            try {
                orders.add(new Order(pName, quantity, price));
            } catch (InvalidOrderException e) {
                System.out.println("Error: " + e.getMessage());
                i--; 
            }
        }

        double[] dailyT = new double[7];
        Random rand = new Random();
        for (int i = 0; i < dailyT.length; i++) {
            dailyT[i] = rand.nextInt(500) + 100; 
        }

        summary(dailyT);

        System.out.print("\nEnter a keyword to filter products (e.g., 'electronics'): ");
        String keyword = sc.nextLine();
        pTotal(orders, keyword);

        sc.close();
    }
}
