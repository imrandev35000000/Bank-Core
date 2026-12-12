package model;

import exception.BankException;

public class SavingsAccount extends Account implements InterestBearing {

    private double interestRate;

    public SavingsAccount(int number, Customer owner, double interestRate) {
        super(number, owner);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public String getType() {
        return "Savings";
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate;
    }

    @Override
    public void addInterest() throws BankException {
        double interest = calculateInterest();

        if (interest > 0) {
            deposit(interest);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " - rate " + interestRate;
    }
}