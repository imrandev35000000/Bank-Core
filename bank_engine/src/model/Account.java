package model;



import exception.AccountClosedException;
import exception.BankException;
import exception.InsufficientFundsException;
import exception.InvalidAmountException;


public abstract class Account implements Identifiable {

    private int number;
    private Customer owner;
    private double balance;
    private boolean closed;

    public Account(int number, Customer owner) {
        this.number = number;
        this.owner = owner;
        this.balance = 0;
        this.closed = false;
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

    public  boolean isClosed(){
        return closed;
    }

    public void deposit(double amount) throws InvalidAmountException, AccountClosedException {
        checkOpen();
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
        balance = balance + amount;
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException, AccountClosedException {
        checkOpen();
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(number, balance, amount);
        }
        balance = balance - amount;
    }

    public void close() throws BankException{
        checkOpen();
        if (balance != 0) {
            throw new BankException("Account " + number + " must be empty before closing (balance: " + balance + " MAD)");
        }
        closed = true;
    }

    private void checkOpen() throws AccountClosedException{
        if (closed) {
            throw new AccountClosedException(number);
        }
    }

    @Override
    public String toString() {
        String text = getType()+ " " + number + " (" + owner.getName() + "): " + balance + " MAD";
        if (closed) {
            text = text + " [CLOSED]";

        }
        return text;
    }

    @Override
    public int getId(){
        return number;
    }
}