import java.util.*;
import java.util.regex.Pattern;

public class cinema {

    private static Scanner sc = new Scanner(System.in);
    private static List<String> titles = new ArrayList<>();
    private static List<String> times = new ArrayList<>();


    private static void addMovie(String title, String time) {
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Movie title cannot be empty.");
            return;
        }

        if (!format(time)) {
            System.out.println("Invalid time format! Correct format: HH:MM (24-hour).");
            return;
        }

        titles.add(title.trim());
        times.add(time.trim());
        System.out.println("Movie added: " + title + " at " + time);
    }

    private static boolean format(String time) {
        if (time == null) return false;
        String regex = "([01]?\\d|2[0-3]):[0-5]\\d"; 
        return Pattern.matches(regex, time.trim());
    }

    private static void display() {
        if (titles.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        System.out.println("\n--- Movie Showtimes ---");
        for (int i = 0; i < titles.size(); i++) {
            System.out.println(String.format("%d. %s at %s", i + 1, titles.get(i), times.get(i)));
        }
    }

    private static void search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return;
        }

        boolean f = false;
        System.out.println("\n--- Search Results ---");
        for (int i = 0; i < titles.size(); i++) {
            try {
                if (titles.get(i).toLowerCase().contains(keyword.toLowerCase())) {
                    System.out.println(String.format("%d. %s at %s", i + 1, titles.get(i), times.get(i)));
                    f = true;
                }
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Error accessing movie list.");
            }
        }

        if (!f) {
            System.out.println("No movies found matching: " + keyword);
        }
    }

    private static String[] generateMovieReport() {
        if (titles.isEmpty()) {
            System.out.println("No movies to report.");
            return new String[0];
        }

        String[] report = new String[titles.size()];
        for (int i = 0; i < titles.size(); i++) {
            report[i] = String.format("%s at %s", titles.get(i), times.get(i));
        }
        return report;
    }

    public static void main(String[] args) {
        boolean e = false;

        while (!e) {
            System.out.println("\n--- Cinema Manager Menu ---");
            System.out.println("1. Add Movie");
            System.out.println("2. Display All Movies");
            System.out.println("3. Search Movie");
            System.out.println("4. Generate Movie Report (Array)");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException ei) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter movie title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter showtime (HH:MM): ");
                    String time = sc.nextLine();
                    addMovie(title, time);
                }
                case 2 -> display();
                case 3 -> {
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();
                    search(keyword);
                }
                case 4 -> {
                    String[] report = generateMovieReport();
                    if (report.length > 0) {
                        System.out.println("\n--- Movie Report Array ---");
                        System.out.println(Arrays.toString(report));
                    }
                }
                case 5 -> {
                    System.out.println("Exiting Cinema Manager. Goodbye!");
                    e = true;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
