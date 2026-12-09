package model;

public abstract class Account {

    private int number;
    private Customer owner;
    private double balance;

    public Account(int number, Customer owner) {
        this.number = number;
        this.owner = owner;
        this.balance = 0;
    }

    public abstract String getType();

    public int getNumber() {
        return number;
    }

    public Customer getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance = balance + amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Not enough money");
        }
        balance = balance - amount;
    }

    @Override
    public String toString() {
        return getType() + number + " (" + owner.getName() + "): " + balance + " MAD";
    }
}