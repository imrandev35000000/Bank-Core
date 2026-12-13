import exception.BankException;
import model.Account;
import model.Customer;
import service.Bank;

public class Main {

    public static void main(String[] args) throws BankException {
        Bank bank = new Bank();

        // 1. A customer needs a name
        try {
            bank.addCustomer("   ");
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        Customer ali = bank.addCustomer("Ali");
        Customer sara = bank.addCustomer("Sara");
        Account a = bank.openCheckingAccount(ali);
        Account b = bank.openCheckingAccount(sara);
        bank.deposit(a.getNumber(), 500);

        // 2. An account with money cannot be closed
        try {
            bank.closeAccount(a.getNumber());
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 3. An empty account can be closed
        bank.closeAccount(b.getNumber());
        System.out.println("Closed: " + b);

        // 4. A closed account refuses every operation
        try {
            bank.deposit(b.getNumber(), 100);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 5. A transfer to a closed account changes nothing
        try {
            bank.transfer(a.getNumber(), b.getNumber(), 200);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("After failed transfer: " + a);

        // 6. A transfer to the same account is refused
        try {
            bank.transfer(a.getNumber(), a.getNumber(), 50);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 7. Empty the account, then close it
        bank.withdraw(a.getNumber(), a.getBalance());
        bank.closeAccount(a.getNumber());

        for (Account account : bank.getAccounts()) {
            System.out.println(account);
        }
    }
}