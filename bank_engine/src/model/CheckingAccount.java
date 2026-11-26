package model;

import java.math.BigDecimal;

import model.enums.AccountType;

public class CheckingAccount extends Account {

    public CheckingAccount(Customer owner) {
        super(owner);
    }

    @Override
    public AccountType getType() {
        return AccountType.CHECKING;
    }

    // Initial version: no overdraft allowed, so the balance must cover the amount.
    // A configurable overdraft limit can be added here later.
    @Override
    protected boolean canWithdraw(BigDecimal amount) {
        return getBalance().compareTo(amount) >= 0;
    }

    @Override
    public String toString() {
        return "Checking account #" + getId()
                + " | Owner: " + getOwner().getFirstName() + " " + getOwner().getLastName()
                + " | Balance: " + getBalance() + " MAD"
                + " | Status: " + getStatus();
    }
}
