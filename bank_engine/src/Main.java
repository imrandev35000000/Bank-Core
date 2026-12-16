import java.util.List;

import exception.BankException;
import model.Account;
import model.CheckingAccount;
import model.Customer;
import model.SavingsAccount;
import repository.Repository;
import service.Bank;

public class Main {

    public static void main(String[] args) throws BankException {
        // 1. One generic class, used with two different types
        Repository<Customer> customers = new Repository<>("Customer");
        Repository<Account> accounts = new Repository<>("Account");

        Customer ali = new Customer(1, "Ali");
        Customer sara = new Customer(2, "Sara");
        customers.add(ali);
        customers.add(sara);
        accounts.add(new CheckingAccount(1001, ali));
        accounts.add(new SavingsAccount(1002, sara, 0.02));

        System.out.println("Found: " + customers.findById(2));
        System.out.println("Found: " + accounts.findById(1002));

        // 2. Duplicate ids are refused
        try {
            customers.add(new Customer(1, "Someone else"));
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 3. Unknown ids throw NotFoundException
        try {
            accounts.findById(9999);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 4. findAll() returns a copy: clearing it does not empty the repository
        List<Account> copy = accounts.findAll();
        copy.clear();
        System.out.println("Accounts still stored: " + accounts.size());

        // 5. remove() and exists()
        customers.remove(2);
        System.out.println("Customer 2 exists? " + customers.exists(2));

        // 6. Bank uses Repository inside, and works exactly as before
        Bank bank = new Bank();
        Customer omar = bank.addCustomer("Omar");
        Account a = bank.openCheckingAccount(omar);
        Account b = bank.openSavingsAccount(omar, 0.02);
        bank.deposit(a.getNumber(), 300);
        bank.transfer(a.getNumber(), b.getNumber(), 100);
        for (Account account : bank.getAccounts()) {
            System.out.println(account);
        }
        try {
            bank.deposit(9999, 50);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}