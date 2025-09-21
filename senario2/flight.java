import java.util.*;

public class flight {

    private static Scanner sc = new Scanner(System.in);

    static class Flight {
        String flino;
        String ori;
        String dest;
        boolean ava;

        public Flight(String flightNumber, String origin, String destination) {
            this.flino = flightNumber;
            this.ori= origin;
            this.dest = destination;
            this.ava = true;
        }
    }

    static class Booking {
        String uName;
        Flight fli;

        public Booking(String userName, Flight flight) {
            this.uName = userName;
            this.fli = flight;
        }
    }


    private static Flight[] inputF() {
        System.out.print("Enter number of available flights: ");
        int n = Integer.parseInt(sc.nextLine());
        Flight[] flights = new Flight[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nFlight " + (i + 1) + ":");
            System.out.print("Flight Number: ");
            String number = sc.nextLine();
            System.out.print("Origin: ");
            String origin = sc.nextLine();
            System.out.print("Destination: ");
            String destination = sc.nextLine();
            flights[i] = new Flight(number, origin, destination);
        }
        return flights;
    }

  private static List<Flight> search(Flight[] flights, String query) {
        List<Flight> results = new ArrayList<>();
        for (Flight f : flights) {
            if (f.flino.toLowerCase().contains(query.toLowerCase()) ||
                f.ori.toLowerCase().contains(query.toLowerCase()) ||
                f.dest.toLowerCase().contains(query.toLowerCase())) {
                results.add(f);
            }
        }
        return results;
    }

    private static void display(List<Flight> flights) {
        System.out.println("\n--- Flights ---");
        for (Flight f : flights) {
            System.out.printf("Flight: %-10s Origin: %-10s Destination: %-10s Status: %s%n",
                    f.flino, f.ori, f.dest, f.ava ? "Available" : "Booked");
        }
    }

    private static void book(List<Booking> bookings, Flight flight, String userName) {
        if (!flight.ava) {
            System.out.println("Sorry! Flight " + flight.flino + " is already booked.");
            return;
        }
        bookings.add(new Booking(userName, flight));
        flight.ava = false;
        System.out.println("Flight " + flight.flino + " successfully booked for " + userName + "!");
    }

    private static void displayBookings(List<Booking> bookings) {
        System.out.println("\n--- User Bookings ---");
        for (Booking b : bookings) {
            System.out.printf("User: %-10s Flight: %-10s From: %-10s To: %-10s%n",
                    b.uName, b.fli.flino, b.fli.ori, b.fli.dest);
        }
    }

    public static void main(String[] args) {
        Flight[] flights = inputF();
        List<Booking> bookings = new ArrayList<>();
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Flight Booking Menu ---");
            System.out.println("1. Search Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. View Bookings");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1 -> {
                    System.out.print("Enter flight number, origin, or destination to search: ");
                    String query = sc.nextLine();
                    List<Flight> results = search(flights, query);
                    if (results.isEmpty()) {
                        System.out.println("No flights found matching '" + query + "'.");
                    } else {
                        display(results);
                    }
                }
                case 2 -> {
                    System.out.print("Enter your name: ");
                    String userName = sc.nextLine();
                    System.out.print("Enter flight number to book: ");
                    String flightNum = sc.nextLine();
                    Flight selected = null;
                    for (Flight f : flights) {
                        if (f.flino.equalsIgnoreCase(flightNum)) {
                            selected = f;
                            break;
                        }
                    }
                    if (selected == null) {
                        System.out.println("Flight not found!");
                    } else {
                        book(bookings, selected, userName);
                    }
                }
                case 3 -> displayBookings(bookings);
                case 4 -> {
                    System.out.println("Exiting system. Goodbye!");
                    exit = true;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
