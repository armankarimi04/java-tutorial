package oop.bank;

// Inheritance (subclass)
public class SavingAccount extends BankAccount {
    // constructor must be defined

    public SavingAccount(String accountHolder, double balance) {
        super(accountHolder, balance);
    }

    // Polymorphism
    @Override
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            // since balance is private, we cannot access it directly
            System.out.println("Withdrawing $ " + amount + " from saving account.");
        } else {
            System.out.println("Insufficient funds.");
        }
    }
}
