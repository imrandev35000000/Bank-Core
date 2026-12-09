package service;

import java.util.ArrayList;
import java.util.List;

import model.Account;
import model.Customer;

public class Bank {

    private List<Customer> customers = new ArrayList<>();
    private List<Account> accounts = new ArrayList<>();

    public Customer addCustomer(String name) {
        Customer customer = new Customer(customers.size() + 1, name);
        customers.add(customer);
        return customer;
    }

    public Account openAccount(Customer owner) {
        Account account = new Account(accounts.size() + 1001, owner);
        accounts.add(account);
        return account;
    }

    public Account findAccount(int number) {
        for (Account account : accounts) {
            if (account.getNumber() == number) {
                return account;
            }
        }
        throw new IllegalArgumentException("Account " + number + " not found");
    }

    public void deposit(int number, double amount) {
        findAccount(number).deposit(amount);
    }

    public void withdraw(int number, double amount) {
        findAccount(number).withdraw(amount);
    }

    public void transfer(int from, int to, double amount) {
        Account source = findAccount(from);
        Account destination = findAccount(to);
        source.withdraw(amount);
        destination.deposit(amount);
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}