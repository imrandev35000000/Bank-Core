package model;
import java.math.BigDecimal;

import model.enums.AccountType;



public class SavingsAccount extends Account{
    public SavingsAccount(Customer owner) {
    super(owner);
    }
    public calculateInterest(){

    }
    public applyInterest(){
        
    }
    public updateInterestRate(newRate){

    }

    @Override
    public AccountType getType() {
        return AccountType.CHECKING;
    }
    @Override 
    public 
    @Override
    public String toString() {
        return "Saving account #" + getId()
                + " | Owner: " + getOwner().getFirstName() + " " + getOwner().getLastName()
                + " | Balance: " + getBalance() + " MAD"
                + " | Status: " + getStatus();
    }
}
