import java.util.*;

public class Gro {

    private static Scanner sc = new Scanner(System.in);
    private static List<String> gro = new ArrayList<>();
    private static Set<String> it = new HashSet<>();


    private static void add(String item) {
        if (item == null || item.trim().isEmpty()) {
            System.out.println("Cannot add empty item.");
            return;
        }

        item = item.trim().toLowerCase(); 

        if (it.contains(item)) {
            System.out.println("Item already exists in the list: " + item);
            return;
        }

        gro.add(item);
        it.add(item);
        System.out.println("Added: " + item);
    }

    private static void remove(String item) {
        if (item == null || item.trim().isEmpty()) {
            System.out.println("Cannot remove empty item.");
            return;
        }

        item = item.trim().toLowerCase();
        if (!it.contains(item)) {
            System.out.println("Item not found: " + item);
            return;
        }

        gro.remove(item);
        it.remove(item);
        System.out.println("Removed: " + item);
    }

    private static void display() {
        if (gro.isEmpty()) {
            System.out.println("Grocery list is empty.");
            return;
        }

        List<String> sorted = new ArrayList<>(gro);
        Collections.sort(sorted);

        System.out.println("\n--- Grocery List ---");
        for (String item : sorted) {
            System.out.printf("%-20s Category: %s%n", item, cate(item));
        }
    }

    private static String cate(String item) {
        item = item.toLowerCase();
        if (item.contains("milk") || item.contains("cheese") || item.contains("yogurt")) return "Dairy";
        if (item.contains("carrot") || item.contains("tomato") || item.contains("spinach")) return "Vegetables";
        if (item.contains("apple") || item.contains("banana") || item.contains("orange")) return "Fruits";
        return "Others";
    }

    private static String[] checkout() {
        if (gro.isEmpty()) {
            System.out.println("Cannot checkout. Grocery list is empty.");
            return new String[0];
        }
        return gro.toArray(new String[0]);
    }

    public static void main(String[] args) {
        boolean ex = false;

        while (!ex) {
            System.out.println("\n--- Grocery List Menu ---");
            System.out.println("1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Display Sorted List");
            System.out.println("4. Checkout (Convert to Array)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int c;
            try {
                c = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (c) {
                case 1 -> {
                    System.out.print("Enter item to add: ");
                    String item = sc.nextLine();
                    add(item);
                }
                case 2 -> {
                    System.out.print("Enter item to remove: ");
                    String item = sc.nextLine();
                    remove(item);
                }
                case 3 -> display();
                case 4 -> {
                    String[] array = checkout();
                    if (array.length > 0) {
                        System.out.println("\n--- Checkout Array ---");
                        System.out.println(Arrays.toString(array));
                    }
                }
                case 5 -> {
                    System.out.println("Exiting Grocery List App. Goodbye!");
                    ex = true;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
