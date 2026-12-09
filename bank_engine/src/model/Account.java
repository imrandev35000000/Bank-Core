package model;



import exception.InsufficientFundsException;
import exception.InvalidAmountException;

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

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
        balance = balance + amount;
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(number, balance, amount);
        }
        balance = balance - amount;
    }

    @Override
    public String toString() {
        return getType()+ " " + number + " (" + owner.getName() + "): " + balance + " MAD";
    }
}