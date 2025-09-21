import java.util.*;

public class book {

    private static Scanner sc = new Scanner(System.in);
    private static List<String> books = new ArrayList<>();


    private static void add(String title, String author) {
        if (title == null || title.trim().isEmpty() || author == null || author.trim().isEmpty()) {
            System.out.println("Invalid input! Title and Author cannot be empty.");
            return;
        }

        String entry = title.trim() + " - " + author.trim();
        books.add(entry);
        System.out.println("Book added: " + entry);
    }

    private static void sort() {
        if (books.isEmpty()) {
            System.out.println("Bookshelf is empty. Nothing to sort.");
            return;
        }

        books.sort(Comparator.naturalOrder());
        System.out.println("Books sorted alphabetically by title.");
    }

    private static void search(String author) {
        if (author == null || author.trim().isEmpty()) {
            System.out.println("Author cannot be empty.");
            return;
        }

        boolean f = false;
        System.out.println("\n--- Search Results ---");
        try {
            for (String book : books) {
                String[] parts = book.split(" - ");
                if (parts.length != 2) throw new Exception("Invalid book format in list.");
                if (parts[1].equalsIgnoreCase(author.trim())) {
                    System.out.println(book);
                    f = true;
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        if (!f) {
            System.out.println("No books found by author: " + author);
        }
    }

    private static String[] ToArray() {
        if (books.isEmpty()) {
            System.out.println("Bookshelf is empty. Nothing to export.");
            return new String[0];
        }

        String[] arr= new String[books.size()];
        arr = books.toArray(arr);
        System.out.println("\nBooks exported to array.");
        return arr ;
    }

    private static void display() {
        if (books.isEmpty()) {
            System.out.println("Bookshelf is empty.");
            return;
        }

        System.out.println("\n--- All Books ---");
        for (int i = 0; i < books.size(); i++) {
            System.out.println(String.format("%d. %s", i + 1, books.get(i)));
        }
    }

    public static void main(String[] args) {
        boolean ex = false;

        while (!ex) {
            System.out.println("\n--- Digital Bookshelf Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Sort Books Alphabetically");
            System.out.println("4. Search by Author");
            System.out.println("5. Export Books to Array");
            System.out.println("6. Exit");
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
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter book author: ");
                    String author = sc.nextLine();
                    add(title, author);
                }
                case 2 -> display();
                case 3 -> sort();
                case 4 -> {
                    System.out.print("Enter author to search: ");
                    String au = sc.nextLine();
                    search(au);
                }
                case 5 -> {
                    String[] expo =ToArray();
                    if (expo.length > 0) {
                        System.out.println(Arrays.toString(expo));
                    }
                }
                case 6 -> {
                    System.out.println("Exiting Digital Bookshelf. Goodbye!");
                    ex = true;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
