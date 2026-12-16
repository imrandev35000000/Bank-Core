import exception.BankException;
import model.Account;
import model.Customer;
import model.Transaction;
import service.Bank;

public class Main {

    public static void main(String[] args) throws BankException {
        Bank bank = new Bank();
        Customer ali = bank.addCustomer("Ali");
        Customer sara = bank.addCustomer("Sara");
        Account a = bank.openCheckingAccount(ali);
        Account b = bank.openSavingsAccount(sara, 0.02);

        // 1. Successful operations are recorded
        bank.deposit(a.getNumber(), 500);
        bank.withdraw(a.getNumber(), 100);
        bank.transfer(a.getNumber(), b.getNumber(), 200);
        bank.addInterest(b.getNumber());

        // 2. Failed operations are NOT recorded
        try {
            bank.withdraw(a.getNumber(), 9999);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            bank.deposit(a.getNumber(), -50);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            bank.transfer(a.getNumber(), 9999, 10);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 3. History of each account
        System.out.println("History of " + a.getNumber() + ":");
        for (Transaction transaction : bank.getHistory(a.getNumber())) {
            System.out.println("  " + transaction);
        }
        System.out.println("History of " + b.getNumber() + ":");
        for (Transaction transaction : bank.getHistory(b.getNumber())) {
            System.out.println("  " + transaction);
        }

        // 4. 4 operations succeeded, 3 failed: only 4 are recorded
        System.out.println("Total transactions: " + bank.getAllTransactions().size());

        for (Account account : bank.getAccounts()) {
            System.out.println(account);
        }
    }
}