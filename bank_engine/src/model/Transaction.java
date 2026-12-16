package model;

public class Transaction {
    
    private final int id;
    private final String type;
    private final double amount;
    private final int fromAccount;
    private final int toAccount;

    public Transaction(int id, String type, double amount, int fromAccount, int toAccount) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public int getFromAccount() {
        return fromAccount;
    }

    public int getToAccount() {
        return toAccount;
    }

    public boolean involves(int accountNumber) {
        return fromAccount == accountNumber || toAccount == accountNumber;
    }

    @Override
    public String toString() {
        String text = "#" + id + " " + type + " " + amount + " MAD";
        if (fromAccount != 0) {
            text = text + " from " + fromAccount;
        }
        if (toAccount != 0) {
            text = text + " to " + toAccount;
        }
        return text;
    }


}
