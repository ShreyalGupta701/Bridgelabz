import java.util.*;

interface ITransaction {
    void deposit(double amount);
    boolean withdraw(double amount);
    double checkBalance();
}

abstract class Account implements ITransaction {
    protected String accountNumber;
    private double balance; 
    public Account(String accountNumber) { this(accountNumber, 0.0); }
    public Account(String accountNumber, double opening) {
        this.accountNumber = accountNumber;
        this.balance = opening;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) return;
        balance += amount;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }

    @Override
    public double checkBalance() { return balance; }

    public abstract double calculateInterest(); 
}

class Savings extends Account {
    private double rate = 4.0; 

    public Savings(String acct, double opening) { super(acct, opening); }

    @Override
    public double calculateInterest() {
        
        return checkBalance() * rate / 100.0;
    }
}

class Current extends Account {
    private double rate = 1.0; 

    public Current(String acct, double opening) { super(acct, opening); }

    @Override
    public double calculateInterest() {
    
        return checkBalance() * rate / 100.0;
    }
}

public class MyBank {
    public static void main(String[] args) {
        Account s = new Savings("SA1001", 10000);
        Account c = new Current("CA2001", 5000);

        s.deposit(2000);
        c.withdraw(1000);

        System.out.printf("Savings balance ₹%.2f interest ₹%.2f%n", s.checkBalance(), s.calculateInterest());
        System.out.printf("Current balance ₹%.2f interest ₹%.2f%n", c.checkBalance(), c.calculateInterest());
    }
}
