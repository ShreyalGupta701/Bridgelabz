import java.util.*;

public class lib{

    private static Scanner sc = new Scanner(System.in);

    static class Book {
        String title;
        String author;
        String genre;
        boolean available;

        public Book(String title, String author, String genre) {
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.available = true; 
        }
    }

    private static List<Book> input() {
        System.out.print("Enter number of books to add: ");
        int c = Integer.parseInt(sc.nextLine());
        List<Book> library = new ArrayList<>();
        for (int i = 0; i < c; i++) {
            System.out.println("\nBook " + (i + 1) + ":");
            System.out.print("Title: ");
            String title = sc.nextLine();
            System.out.print("Author: ");
            String author = sc.nextLine();
            System.out.print("Genre: ");
            String genre = sc.nextLine();
            library.add(new Book(title, author, genre));
        }
        return library;
    }

    private static void display(List<Book> books) {
        System.out.println("\n--- Library Inventory ---");
        for (Book b : books) {
            System.out.printf("Title: %-25s Author: %-15s Genre: %-10s Status: %s%n",
                    b.title, b.author, b.genre, b.available ? "Available" : "Borrowed");
        }
    }

    private static List<Book> search(List<Book> books, String query) {
        List<Book> r = new ArrayList<>();
        for (Book b : books) {
            if (b.title.toLowerCase().contains(query.toLowerCase()) ||
                b.author.toLowerCase().contains(query.toLowerCase()) ||
                b.genre.toLowerCase().contains(query.toLowerCase())) {
                r.add(b);
            }
        }
        return r;
    }

    private static void borrow(List<Book> books, String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                if (!b.available) {
                    System.out.println("Error: Book '" + title + "' is already borrowed.");
                } else {
                    b.available = false;
                    System.out.println("You have successfully borrowed '" + title + "'.");
                }
                return;
            }
        }
        System.out.println("Error: Book '" + title + "' not found in the inventory.");
    }

    private static void returnB(List<Book> books, String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                b.available = true;
                System.out.println("Book '" + title + "' has been returned successfully.");
                return;
            }
        }
        System.out.println("Error: Book '" + title + "' not found in the inventory.");
    }

    public static void main(String[] args) {
        List<Book> library = input();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Display All Books");
            System.out.println("2. Search Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> display(library);
                case 2 -> {
                    System.out.print("Enter title, author, or genre to search: ");
                    String query = sc.nextLine();
                    List<Book> results = search(library, query);
                    if (results.isEmpty()) {
                        System.out.println("No books found matching '" + query + "'.");
                    } else {
                        display(results);
                    }
                }
                case 3 -> {
                    System.out.print("Enter title of the book to borrow: ");
                    String title = sc.nextLine();
                    borrow(library, title);
                }
                case 4 -> {
                    System.out.print("Enter title of the book to return: ");
                    String title = sc.nextLine();
                    returnB(library, title);
                }
                case 5 -> {
                    System.out.println("Exiting library system. Goodbye!");
                    exit = true;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
