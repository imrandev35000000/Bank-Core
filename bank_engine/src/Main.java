import exception.AccountNotFoundException;
import exception.BankException;
import exception.InsufficientFundsException;
import model.Account;
import model.Customer;
import service.Bank;

public class Main {

    public static void main(String[] args) throws BankException {
        Bank bank = new Bank();

        Customer ali = bank.addCustomer("Ali");
        Customer sara = bank.addCustomer("Sara");
        Account a = bank.openCheckingAccount(ali);
        Account b = bank.openSavingsAccount(sara, 0.02);

        bank.deposit(a.getNumber(), 500);
        bank.withdraw(a.getNumber(), 100);
        bank.transfer(a.getNumber(), b.getNumber(), 150);

        for (Account account : bank.getAccounts()) {
            System.out.println(account);
        }

        // 1. Catch one specific exception
        try {
            bank.withdraw(a.getNumber(), 1000);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 2. Several catch blocks: Java uses the first one that matches
        try {
            bank.deposit(9999, 50);
        } catch (AccountNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (BankException e) {
            System.out.println("Other bank error: " + e.getMessage());
        }

        // 3. Catch the parent: it catches every bank error
        try {
            bank.deposit(a.getNumber(), -20);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("  (it was a " + e.getClass().getSimpleName() + ")");
        }

        // 4. A failed transfer changes nothing
        try {
            bank.transfer(a.getNumber(), b.getNumber(), 5000);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
        for (Account account : bank.getAccounts()) {
            System.out.println(account);
        }
    }
}