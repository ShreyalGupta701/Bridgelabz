import java.util.*;

interface IInteractable {
    void feed();
    void play();
    void sleep();
}

abstract class Pet implements IInteractable {
    protected String name;
    protected String type;
    protected int age;

    private int hunger; 
    private int mood;   
    private int energy; 

    public Pet(String name, String type, int age, int hunger, int mood, int energy) {
        this.name = name;
        this.type = type;
        this.age = age;
        this.hunger = hunger;
        this.mood = mood;
        this.energy = energy;
    }

    public Pet(String name, String type, int age) {
        this.name = name;
        this.type = type;
        this.age = age;
        Random rand = new Random();
        this.hunger = rand.nextInt(50); 
        this.mood = 50 + rand.nextInt(50); 
        this.energy = 50 + rand.nextInt(50); 
    }

    protected void changeHunger(int amount) {
        hunger = Math.max(0, Math.min(100, hunger + amount));
    }

    protected void changeMood(int amount) {
        mood = Math.max(0, Math.min(100, mood + amount));
    }

    protected void changeEnergy(int amount) {
        energy = Math.max(0, Math.min(100, energy + amount));
    }

    public int getHunger() { return hunger; }
    public int getMood() { return mood; }
    public int getEnergy() { return energy; }

    public abstract void makeSound();

    @Override
    public String toString() {
        return type + " " + name + " (Age: " + age + ") | Hunger: " + hunger +
               ", Mood: " + mood + ", Energy: " + energy;
    }
}

class Dog extends Pet {
    public Dog(String name, int age) {
        super(name, "Dog", age);
    }

    public Dog(String name, int age, int hunger, int mood, int energy) {
        super(name, "Dog", age, hunger, mood, energy);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof! 🐶");
    }

    @Override
    public void feed() {
        changeHunger(-20);
        changeMood(10);
        System.out.println(name + " enjoyed the meal!");
    }

    @Override
    public void play() {
        changeMood(20);
        changeEnergy(-15);
        changeHunger(10);
        System.out.println(name + " is playing fetch!");
    }

    @Override
    public void sleep() {
        changeEnergy(30);
        changeHunger(5);
        System.out.println(name + " is sleeping peacefully...");
    }
}

class Cat extends Pet {
    public Cat(String name, int age) {
        super(name, "Cat", age);
    }

    public Cat(String name, int age, int hunger, int mood, int energy) {
        super(name, "Cat", age, hunger, mood, energy);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow! 🐱");
    }

    @Override
    public void feed() {
        changeHunger(-15);
        changeMood(5);
        System.out.println(name + " nibbled some food.");
    }

    @Override
    public void play() {
        changeMood(15);
        changeEnergy(-10);
        changeHunger(8);
        System.out.println(name + " is chasing a toy!");
    }

    @Override
    public void sleep() {
        changeEnergy(25);
        changeHunger(5);
        System.out.println(name + " is napping on the couch...");
    }
}

class Bird extends Pet {
    public Bird(String name, int age) {
        super(name, "Bird", age);
    }

    public Bird(String name, int age, int hunger, int mood, int energy) {
        super(name, "Bird", age, hunger, mood, energy);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Tweet! 🐦");
    }

    @Override
    public void feed() {
        changeHunger(-10);
        changeMood(5);
        System.out.println(name + " pecked at some seeds.");
    }

    @Override
    public void play() {
        changeMood(10);
        changeEnergy(-5);
        changeHunger(5);
        System.out.println(name + " is flying around happily!");
    }

    @Override
    public void sleep() {
        changeEnergy(20);
        changeHunger(3);
        System.out.println(name + " is resting on the perch...");
    }
}

public class pet {
    public static void main(String[] args) {
        Pet dog = new Dog("Buddy", 3);
        Pet cat = new Cat("Whiskers", 2, 30, 70, 80); 
        Pet bird = new Bird("Tweety", 1);

        System.out.println(dog);
        dog.makeSound();
        dog.feed();
        dog.play();
        System.out.println(dog);

        System.out.println("\n" + cat);
        cat.makeSound();
        cat.play();
        cat.sleep();
        System.out.println(cat);

        System.out.println("\n" + bird);
        bird.makeSound();
        bird.feed();
        bird.sleep();
        System.out.println(bird);
    }
}
