import java.util.*;

public class diet {

    private static Scanner sc = new Scanner(System.in);
    private static List<String> meals = new ArrayList<>();
    private static List<Integer> cal = new ArrayList<>();
    private static final int CALORIE_LIMIT = 2500;


    // Add a meal
    private static void add(String meal, int calo) {
        if (meal == null || meal.trim().isEmpty()) {
            System.out.println("Meal name cannot be empty.");
            return;
        }
        if (calo < 0) {
            System.out.println("Calorie value cannot be negative.");
            return;
        }

        int t = total() + calo;
        if (t > CALORIE_LIMIT) {
            System.out.println("OverLimitException: Adding this meal exceeds daily limit of " + CALORIE_LIMIT + " calories!");
            return;
        }

        meals.add(meal.trim());
        cal.add(calo);
        System.out.println("Meal added: " + meal + " (" + calo + " cal). Total: " + t + " cal");
    }

    private static int total() {
        int sum = 0;
        for (int cal : cal) {
            sum += cal;
        }
        return sum;
    }

    private static void report() {
        if (meals.isEmpty()) {
            System.out.println("No meals logged yet.");
            return;
        }

        System.out.println("\n--- Daily Meal Report ---");
        for (int i = 0; i < meals.size(); i++) {
            System.out.println(String.format("%d. %s - %d cal", i + 1, meals.get(i), cal.get(i)));
        }
        System.out.println("Total Calories: " + total() + " cal");
    }

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- FitLogger Menu ---");
            System.out.println("1. Add Meal");
            System.out.println("2. View Meal Report");
            System.out.println("3. View Total Calories");
            System.out.println("4. Exit");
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
                    System.out.print("Enter meal name: ");
                    String meal = sc.nextLine();
                    int cal;
                    try {
                        System.out.print("Enter calories: ");
                        cal = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid calorie input! Must be a number.");
                        break;
                    }
                    add(meal, cal);
                }
                case 2 -> report();
                case 3 -> System.out.println("Total Calories so far: " + total() + " cal");
                case 4 -> {
                    System.out.println("Exiting DietPlan. Goodbye!");
                    exit = true;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
