package exception;

public class InsufficientFundsException extends BankException {

    public InsufficientFundsException(int accountNumber, double balance, double amount) {
        super("Not enough money in account " + accountNumber
                + " (balance: " + balance + " MAD, requested: " + amount + " MAD)");
    }
}