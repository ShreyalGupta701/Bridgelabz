import java.util.*;

interface IS {
    void schedule();
    void reschedule(Date newDate);
    void cancel();
}

class User {
    private String name;
    private String email;   
    private String phone;

    public User(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

}

abstract class Event implements IS {
    private final String eventId; 
    protected String eventName;
    protected String location;
    protected Date date;
    protected int attendees;
    private double venueCost;
    private double serviceCost;
    private double discount;
    private String status = "CREATED";
    protected User organizer;

    public Event(String eventId, String eventName, String location, Date date, int attendees, double venueCost, User organizer) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.location = location;
        this.date = date;
        this.attendees = attendees;
        this.venueCost = venueCost;
        this.serviceCost = 0;
        this.discount = 0;
        this.organizer = organizer;
    }

    public Event(String eventId, String eventName, String location, Date date, int attendees, double venueCost, double serviceCost, double discount, User organizer) {
        this(eventId, eventName, location, date, attendees, venueCost, organizer);
        this.serviceCost = serviceCost;
        this.discount = discount;
    }

    public double cal() {
        return (venueCost + serviceCost) - discount;
    }

    public String getEventId() {
        return eventId; 
    }

    protected void updateStatus(String newStatus) {
        if (newStatus.equals("SCHEDULED") || newStatus.equals("CANCELLED") || newStatus.equals("RESCHEDULED")) {
            this.status = newStatus;
        }
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return eventName + " at " + location + " on " + date + " | Attendees: " + attendees +
               " | Organizer: " + organizer.getName() +
               " | Cost: " + cal() +
               " | Status: " + status;
    }
}

class Birthday extends Event {
    public Birthday (String eventId, String eventName, String location, Date date, int attendees, double venueCost, User organizer) {
        super(eventId, eventName, location, date, attendees, venueCost, organizer);
    }

    public Birthday(String eventId, String eventName, String location, Date date, int attendees, double venueCost, double serviceCost, double discount, User organizer) {
        super(eventId, eventName, location, date, attendees, venueCost, serviceCost, discount, organizer);
    }

    @Override
    public void schedule() {
        System.out.println("🎂 Birthday Event scheduled with cake and decorations!");
        updateStatus("SCHEDULED");
    }

    @Override
    public void reschedule(Date newDate) {
        this.date = newDate;
        System.out.println("🎂 Birthday Event rescheduled to: " + newDate);
        updateStatus("RESCHEDULED");
    }

    @Override
    public void cancel() {
        System.out.println("🎂 Birthday Event cancelled!");
        updateStatus("CANCELLED");
    }
}

class Conference extends Event {
    public Conference(String eventId, String eventName, String location, Date date, int attendees, double venueCost, User organizer) {
        super(eventId, eventName, location, date, attendees, venueCost, organizer);
    }

    public Conference(String eventId, String eventName, String location, Date date, int attendees, double venueCost, double serviceCost, double discount, User organizer) {
        super(eventId, eventName, location, date, attendees, venueCost, serviceCost, discount, organizer);
    }

    @Override
    public void schedule() {
        System.out.println("📊 Conference scheduled with projector and mic setup!");
        updateStatus("SCHEDULED");
    }

    @Override
    public void reschedule(Date newDate) {
        this.date = newDate;
        System.out.println("📊 Conference rescheduled to: " + newDate);
        updateStatus("RESCHEDULED");
    }

    @Override
    public void cancel() {
        System.out.println("📊 Conference cancelled!");
        updateStatus("CANCELLED");
    }
}

public class event {
    public static void main(String[] args) {
        User u1 = new User("Alice", "alice@email.com", "1234567890");
        User u2 = new User("Bob", "bob@email.com", "9876543210");

        Event birthday = new Birthday ("E001", "Alice's Birthday", "City Hall", new Date(), 50, 10000, 5000, 1000, u1);
        Event conference = new Conference("E002", "Tech Conference", "Expo Center", new Date(), 200, 50000, u2);

        birthday.schedule();
        System.out.println(birthday);

        conference.schedule();
        System.out.println(conference);

        birthday.reschedule(new Date(System.currentTimeMillis() + 86400000)); 
        System.out.println(birthday);

        conference.cancel();
        System.out.println(conference);
    }
}
