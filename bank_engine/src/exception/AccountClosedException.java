package exception;

public class AccountClosedException extends BankException {
    
    public AccountClosedException(int accountNumber){
        super("Account " + accountNumber + " is closed");
    }    
}
