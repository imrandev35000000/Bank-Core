package exception;

public class AccountNotFoundException extends BankException {

    public AccountNotFoundException(int accountNumber) {
        super("Account " + accountNumber + " not found");
    }
}