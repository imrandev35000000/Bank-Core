package model;

public class CheckingAccount extends Account {

    public CheckingAccount(int number, Customer owner) {
        super(number, owner);
    }

    @Override
    public String getType() {
        return "Checking";
    }
}