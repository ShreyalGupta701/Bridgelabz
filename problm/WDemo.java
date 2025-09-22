import java.util.*;

// ---------- Transfer Interface ----------
interface Transfer {
    boolean transferTo(User receiver, double amount);
}

// ---------- Transaction ----------
class Trans {
    private final Date time;
    private final String from;
    private final String to;
    private final double amount;

    public Trans(String from, String to, double amount) {
        this.time = new Date();
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s -> %s : ₹%.2f", time, from, to, amount);
    }
}

// ---------- Wallet Base ----------
abstract class Wallet implements Transfer {
    protected String ownerId;
    private double balance;
    protected List<Trans> history = new ArrayList<>();

    public Wallet(String ownerId) {
        this(ownerId, 0.0);
    }

    public Wallet(String ownerId, double openingBalance) {
        this.ownerId = ownerId;
        this.balance = openingBalance;
    }

    public double bal() {
        return balance;
    }

    protected void change(double delta) {
        balance += delta;
        if (balance < 0) balance = 0;
    }

    public List<Trans> getHistory() {
        return Collections.unmodifiableList(history);
    }

    @Override
    public boolean transferTo(User receiverUser, double amount) {
        Wallet receiver = receiverUser.getWallet();
        if (amount <= 0 || amount > this.balance) return false;

        double fee = calculateFee(amount);
        double totalDeduct = amount + fee;

        if (totalDeduct > this.balance) return false; // prevent overdraft

        change(-totalDeduct);
        receiver.change(amount);

        Trans tx = new Trans(ownerId, receiver.ownerId, amount);
        history.add(tx);
        receiver.history.add(tx);

        return true;
    }

    protected abstract double calculateFee(double amount);
}

class PersonalW extends Wallet {
    public PersonalW(String ownerId, double openingBalance) {
        super(ownerId, openingBalance);
    }

    @Override
    protected double calculateFee(double amount) {
        return amount * 0.005; 
    }
}

class BusinessW extends Wallet {
    public BusinessW(String ownerId, double openingBalance) {
        super(ownerId, openingBalance);
    }

    @Override
    protected double calculateFee(double amount) {
        return amount * 0.01; 
    }
}

// ---------- User ----------
class User {
    private String userId;
    private String name;
    private Wallet wallet;

    public User(String userId, String name, Wallet wallet) {
        this.userId = userId;
        this.name = name;
        this.wallet = wallet;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void printBalance() {
        System.out.printf("%s balance: ₹%.2f%n", name, wallet.bal());
    }
}

public class WDemo {
    public static void main(String[] args) {
        User u1 = new User("U1", "Suman", new PersonalW("U1", 1000));
        User u2 = new User("U2", "Priya", new BusinessW("U2", 5000));

        u1.printBalance();
        u2.printBalance();

        boolean ok = u1.getWallet().transferTo(u2, 200);
        System.out.println("Transfer success: " + ok);

        u1.printBalance();
        u2.printBalance();

        for (Trans t : u1.getWallet().getHistory()) {
            System.out.println(t);
        }
    }
}
