package model;

public class SavingsAccount extends Account {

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
    public String toString() {
        return super.toString() + " - rate " + interestRate;
    }
}