import java.util.*;

public class reverse {

    private static Scanner sc = new Scanner(System.in);

    static class Flight {
        String fli;
        String dest;
        String dTime;
        int totalS;
        boolean[] seats; 
        public Flight(String flightNumber, String destination, String departureTime, int totalSeats) {
            this.fli = flightNumber;
            this.dest = destination;
            this.dTime = departureTime;
            this.totalS= totalSeats;
            this.seats = new boolean[totalSeats]; 
        }

        public int ava() {
            int co = 0;
            for (boolean seat : seats) if (!seat) co++;
            return co;
        }
    }


    private static List<Flight> input() {
        System.out.print("Enter number of flights: ");
        int n = Integer.parseInt(sc.nextLine());
        List<Flight> flights = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("\nFlight " + (i + 1) + ":");
            System.out.print("Flight number: ");
            String fn = sc.nextLine();
            System.out.print("Destination: ");
            String dest = sc.nextLine();
            System.out.print("Departure time (HH:MM): ");
            String dep = sc.nextLine();

            int seats;
            while (true) {
                try {
                    System.out.print("Total seats: ");
                    seats = Integer.parseInt(sc.nextLine());
                    if (seats <= 0) {
                        System.out.println("Seats must be positive.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter a valid number.");
                }
            }

            flights.add(new Flight(fn, dest, dep, seats));
        }
        return flights;
    }

    private static void searchFlights(List<Flight> flights, String query) {
        List<Flight> r = new ArrayList<>();
        for (Flight f : flights) {
            if (f.dest.equalsIgnoreCase(query) || f.dTime.equalsIgnoreCase(query)) {
                r.add(f);
            }
        }
        if (r.isEmpty()) {
            System.out.println("No flights found for query: " + query);
        } else {
            display(r);
        }
    }

    private static void display(List<Flight> flights) {
        System.out.println("\n--- Flights ---");
        for (Flight f : flights) {
            System.out.printf("Flight: %-10s Destination: %-15s Departure: %-8s Available Seats: %-3d%n",
                    f.fli, f.dest, f.dTime, f.ava());
        }
    }

    private static void reserve(List<Flight> flights, String flightNumber) {
        for (Flight f : flights) {
            if (f.fli.equalsIgnoreCase(flightNumber)) {
                if (f.ava() == 0) {
                    System.out.println("Flight fully booked! Cannot reserve.");
                    return;
                }
                for (int i = 0; i < f.seats.length; i++) {
                    if (!f.seats[i]) {
                        f.seats[i] = true;
                        System.out.println("Seat " + (i + 1) + " reserved successfully.");
                        return;
                    }
                }
            }
        }
        System.out.println("Flight number not found: " + flightNumber);
    }

    private static void cancel(List<Flight> flights, String flightNumber) {
        for (Flight f : flights) {
            if (f.fli.equalsIgnoreCase(flightNumber)) {
                for (int i = f.seats.length - 1; i >= 0; i--) { 
                    if (f.seats[i]) {
                        f.seats[i] = false;
                        System.out.println("Reservation for seat " + (i + 1) + " canceled.");
                        return;
                    }
                }
                System.out.println("No reservations to cancel on this flight.");
                return;
            }
        }
        System.out.println("Flight number not found: " + flightNumber);
    }

    public static void main(String[] args) {
        List<Flight> flights = input();

        while (true) {
            System.out.println("\n--- Flight Reservation Menu ---");
            System.out.println("1. Search Flights");
            System.out.println("2. Reserve Seat");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. Display All Flights");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter destination or departure time to search: ");
                    String query = sc.nextLine();
                    searchFlights(flights, query);
                }
                case 2 -> {
                    System.out.print("Enter flight number to reserve a seat: ");
                    String fn = sc.nextLine();
                    reserve(flights, fn);
                }
                case 3 -> {
                    System.out.print("Enter flight number to cancel a reservation: ");
                    String fn = sc.nextLine();
                    cancel(flights, fn);
                }
                case 4 -> display(flights);
                case 5 -> {
                    System.out.println("Exiting Flight Reservation System. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
