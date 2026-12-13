package service;

import java.util.ArrayList;
import java.util.List;

import model.Account;
import model.CheckingAccount;
import model.Customer;
import model.SavingsAccount;
import model.InterestBearing;

import exception.AccountNotFoundException;
import exception.BankException;

import exception.AccountClosedException;
import exception.InvalidDataException;

public class Bank {

    private List<Customer> customers = new ArrayList<>();
    private List<Account> accounts = new ArrayList<>();

    public Customer addCustomer(String name) throws InvalidDataException {
        Customer customer = new Customer(customers.size() + 1, name);
        customers.add(customer);
        return customer;
    }

    public Account openCheckingAccount(Customer owner) {
        Account account = new CheckingAccount(accounts.size() + 1001, owner);
        accounts.add(account);
        return account;
    }

    public Account openSavingsAccount(Customer owner, double interestRate) {
        Account account = new SavingsAccount(accounts.size() + 1001, owner, interestRate);
        accounts.add(account);
        return account;
    }

    public Account findAccount(int number) throws AccountNotFoundException {
        for (Account account : accounts) {
            if (account.getNumber() == number) {
                return account;
            }
        }
        throw new AccountNotFoundException(number);
    }

    public void deposit(int number, double amount) throws BankException {
        findAccount(number).deposit(amount);
    }

    public void withdraw(int number, double amount) throws BankException{
        findAccount(number).withdraw(amount);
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
        interestAccount.addInterest();
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}