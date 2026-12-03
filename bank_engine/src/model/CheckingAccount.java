package model;
<<<<<<< HEAD
public class CheckingAccount {
=======

import java.math.BigDecimal;
>>>>>>> f5b2a2091cac0430352ab95c23458d5962de8911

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
