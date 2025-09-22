import java.util.*;

interface ITrackable {
    void startWorkout();
    void stopWorkout();
}

class UserProfile {
    private String name;
    private int age;
    private double weight;   
    private String goal;
    private int dailyCalorieTarget;

    public UserProfile(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.goal = "Stay Healthy";
        this.dailyCalorieTarget = 2000; 
    }

    public UserProfile(String name, int age, double weight, String goal, int dailyCalorieTarget) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.goal = goal;
        this.dailyCalorieTarget = dailyCalorieTarget;
    }

    public double getWeight() {
        return weight;
    }

    public String getName() {
        return name;
    }

    public int getDailyCalorieTarget() {
        return dailyCalorieTarget;
    }

    public String getGoal() {
        return goal;
    }
}

abstract class Workout implements ITrackable {
    protected String type;
    protected int duration; 
    protected int caloriesBurned;
    private boolean active;

    private List<String> logs = new ArrayList<>();

    public Workout(String type, int duration) {
        this.type = type;
        this.duration = duration;
        this.caloriesBurned = 0;
        this.active = false;
    }

    public abstract void calculateCalories();

    protected void addLog(String log) {
        logs.add(log);
    }

    public List<String> getLogs() {
        return Collections.unmodifiableList(logs); 
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    @Override
    public void startWorkout() {
        active = true;
        addLog(type + " workout started for " + duration + " mins.");
    }

    @Override
    public void stopWorkout() {
        active = false;
        calculateCalories();
        addLog(type + " workout stopped. Calories burned: " + caloriesBurned);
    }

    @Override
    public String toString() {
        return type + " Workout | Duration: " + duration + " mins | Calories: " + caloriesBurned;
    }
}

class CardioWorkout extends Workout {
    public CardioWorkout(int duration) {
        super("Cardio", duration);
    }

    @Override
    public void calculateCalories() {
        this.caloriesBurned = duration * 8;
    }
}

class SWorkout extends Workout {
    public SWorkout(int duration) {
        super("Strength", duration);
    }

    @Override
    public void calculateCalories() {
        this.caloriesBurned = duration * 6 + 50;
    }
}

public class fit {
    public static void main(String[] args) {
        UserProfile user = new UserProfile("Alice", 25, 65.0, "Weight Loss", 1800);

        Workout w1 = new CardioWorkout(30);
        Workout w2 = new SWorkout(45);

        w1.startWorkout();
        w1.stopWorkout();
        System.out.println(w1);

        w2.startWorkout();
        w2.stopWorkout();
        System.out.println(w2);

        int totalBurned = w1.getCaloriesBurned() + w2.getCaloriesBurned();
        int progress = user.getDailyCalorieTarget() - totalBurned;

        System.out.println(user.getName() + "'s Goal: " + user.getGoal());
        System.out.println("Daily Calorie Target: " + user.getDailyCalorieTarget());
        System.out.println("Calories Burned Today: " + totalBurned);
        System.out.println("Remaining: " + progress);

        System.out.println("\nWorkout Logs:");
        for (String log : w1.getLogs()) {
            System.out.println(log);
        }
        for (String log : w2.getLogs()) {
            System.out.println(log);
        }
    }
}
