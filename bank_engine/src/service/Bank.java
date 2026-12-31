package service;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

import model.Account;
import model.CheckingAccount;
import model.Customer;
import model.SavingsAccount;
import model.InterestBearing;
import model.Transaction;
import repository.Repository;
import exception.AccountClosedException;
import exception.BankException;
import exception.NotFoundException;

public class Bank {

    private Repository<Customer> customers = new Repository<>("Customer");
    private Repository<Account> accounts = new Repository<>("Account");
    private List<Transaction> transactions = new ArrayList<>();
    private int nextCustomerId = 1;

    public Customer addCustomer(String name) throws BankException {
        Customer customer = new Customer(nextCustomerId, name);
        customers.add(customer);
        nextCustomerId++;
        return customer;
    }

    public Customer findCustomer(int id) throws NotFoundException {
        return customers.findById(id);
    }

    public List<Customer> getAllCustomers() {
        return customers.findAll();
    }

    public void renameCustomer(int id, String newName) throws BankException {
        findCustomer(id).setName(newName);
    }

    public List<Account> getAccountsOf(int customerId) throws NotFoundException {
        findCustomer(customerId);
        List<Account> result = new ArrayList<>();
        for (Account account : accounts.findAll()) {
            if (account.getOwner().getId() == customerId) {
                result.add(account);
            }
        }
        return result;
    }

    public void deleteCustomer(int id) throws BankException {
        List<Account> owned = getAccountsOf(id);
        if (!owned.isEmpty()) {
            throw new BankException("Customer " + id + " still has " + owned.size() + " account(s)");
        }
        customers.remove(id);
    }

    public Account openCheckingAccount(Customer owner) throws BankException{
        findCustomer(owner.getId());
        Account account = new CheckingAccount(accounts.size() + 1001, owner);
        accounts.add(account);
        return account;
    }

    public Account openSavingsAccount(Customer owner, double interestRate) throws BankException {
        findCustomer(owner.getId());
        Account account = new SavingsAccount(accounts.size() + 1001, owner, interestRate);
        accounts.add(account);
        return account;
    }

    public Account findAccount(int number) throws NotFoundException {
        return accounts.findById(number);
    }

    public void deposit(int number, double amount) throws BankException {
        findAccount(number).deposit(amount);
        record("DEPOSIT", amount, 0, number);                       
    }

    public void withdraw(int number, double amount) throws BankException{
        findAccount(number).withdraw(amount);
        record("WITHDRAWAL", amount, number, 0);                       
    }

    public void transfer(int from, int to, double amount) throws BankException{
        if (from == to) {
            throw new BankException("cannot transfer to the same account");
        }
        Account source = findAccount(from);
        Account destination = findAccount(to);

        if (destination.isClosed()) {
            throw new AccountClosedException(to);
        }
        source.withdraw(amount);
        destination.deposit(amount);
        record("TRANSFER", amount, from, to);                       
    }

    public void closeAccount(int number) throws BankException {
        findAccount(number).close();
    }



    public void addInterest(int number) throws BankException{
        Account account = findAccount(number);
        if (!(account instanceof InterestBearing)) {
            throw new BankException("Account " + number+ " does not earn interest" );
        }
        InterestBearing interestAccount = (InterestBearing) account;
        double interest = interestAccount.calculateInterest(); 
        interestAccount.addInterest();
        if (interest > 0) {
            record("INTEREST", interest, 0, number);
        }
        
    }

    private void record(String type, double amount, int fromAccount, int toAccount) {
        Transaction transaction = new Transaction(transactions.size() + 1, type, amount, fromAccount, toAccount);
        transactions.add(transaction);
    }

    public List<Account> getAccounts() {
        return accounts.findAll();
    }

    public List<Transaction> getHistory(int number) throws NotFoundException{
        findAccount(number);
        List<Transaction> result = new ArrayList<>();
        for(Transaction transaction : transactions){
            if (transaction.involves(number)) {
                result.add(transaction);
            }
        }
        return result;
    }


    public List<Transaction> getAllTransactions(){
        return new ArrayList<>(transactions);
    }

    public void saveTransactionsToFile(String fileName) throws IOException {
        FileWriter writer = new FileWriter(fileName);
        writer.write("=== All transactions ===\n");
        for (Transaction transaction : transactions) {
            writer.write(transaction.toString() + "\n");
        }
        writer.write("Total: " + transactions.size() + " transaction(s)\n");
        writer.close();
    }
}