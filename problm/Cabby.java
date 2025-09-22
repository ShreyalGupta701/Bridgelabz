import java.util.*;

interface IR {
    Ride Ride(String riderId, String vehicleType, double distanceKm);
    void endRide(Ride r);
}

class Ve {
    protected String vehicleN;
    protected int capacity;
    protected String type;

    public Ve(String vehicleNumber, int capacity, String type) {
        this.vehicleN = vehicleNumber;
        this.capacity = capacity;
        this.type = type;
    }

    public double base() { 
        return 10.0;
    }
}

class Mini extends Ve{
    public Mini(String vehicleNumber, int capacity) { super(vehicleNumber, capacity, "Mini"); }
    @Override public double base() { return 8.0; }
}

class Sedan extends Ve {
    public Sedan(String vehicleNumber, int capacity) { super(vehicleNumber, capacity, "Sedan"); }
    @Override public double base() { return 12.0; }
}

class SUV extends Ve {
    public SUV(String vehicleNumber, int capacity) { super(vehicleNumber, capacity, "SUV"); }
    @Override public double base() { return 18.0; }
}

class Dri {
    private String name;
    private String license;
    private double rate; 

    public Dri(String name, String license, double rating) {
        this.name = name;
        this.license = license;
        this.rate = rating;
    }

    public String getName() { return name; }
    public double getRating() { return rate; }
}

class Ride {
    String rideId;
    Ve vehicle;
    Dri driver;
    String riderId;
    double distKm;
    private double fare; 

    public Ride(String rideId, Ve vehicle, Dri driver, String riderId, double distanceKm) {
        this.rideId = rideId;
        this.vehicle = vehicle;
        this.driver = driver;
        this.riderId = riderId;
        this.distKm = distanceKm;
        this.fare = 0.0;
    }

    void setFare(double fare) { this.fare = fare; }
    double getFare() { return fare; }
}

class service implements IR {
    private Map<String, Dri> drivers = new HashMap<>();
    private int idSeq = 1;

    public void regdriver(String id, Dri d) { drivers.put(id, d); }

    @Override
    public Ride Ride(String riderId, String vehicleType, double distanceKm) {
        Dri d = drivers.values().stream().findFirst().orElse(null);
        if (d == null) return null;
        Ve v = switch(vehicleType.toLowerCase()) {
            case "mini" -> new Mini("MH01MIN" + idSeq, 4);
            case "sedan" -> new Sedan("MH01SED" + idSeq, 4);
            case "suv" -> new SUV("MH01SUV" + idSeq, 6);
            default -> new Sedan("MH01DEF" + idSeq, 4);
        };
        Ride ride = new Ride("R" + (idSeq++), v, d, riderId, distanceKm);
        double fare = cal(v, distanceKm);
        ride.setFare(fare);
        System.out.printf("Booked %s for %s: fare ₹%.2f%n", v.type, riderId, fare);
        return ride;
    }

    private double cal(Ve v, double distanceKm) {
        double base = 50; 
        double fare = base + (distanceKm * v.base());
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        if (hour >= 18 && hour <= 20) fare *= 1.2; 
        return fare;
    }

    @Override
    public void endRide(Ride r) {
        System.out.printf("Ride %s ended. Fare: ₹%.2f. Driver: %s%n", r.rideId, r.getFare(), r.driver.getName());
    }
}

public class Cabby {
    public static void main(String[] args) {
        service service = new service();
        service.regdriver("D1", new Dri("Suresh", "LIC123", 4.8));

        Ride r = service.Ride("Rider42", "suv", 12.5);
        if (r != null) service.endRide(r);
    }
}
