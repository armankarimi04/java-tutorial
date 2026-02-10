package oop.bank;


// Abstraction (don't use directly, create child classes) (superclass)
public abstract class BankAccount {

    // private access modifier will protect this field from other classes
    // Encapsulation
    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // getters and setters (should be used with private attributes) (also Encapsulation)
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    // Polymorphism (each individual child will have different behavior for this method)
    public abstract void withdraw(double amount);
}
