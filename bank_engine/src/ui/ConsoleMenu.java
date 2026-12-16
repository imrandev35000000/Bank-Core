package ui;

import java.util.List;
import java.util.Scanner;

import exception.BankException;
import model.Account;
import model.Customer;
import model.Transaction;
import service.Bank;

public class ConsoleMenu {
    private Bank bank;
    private Scanner scanner = new Scanner(System.in);

    public ConsoleMenu(Bank bank) {
        this.bank = bank;
    }

    public void start() {
        System.out.println("=== Mini Bank Engine ===");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Your choice: ");
            if (choice == 0) {
                running = false;
            } else {
                try {
                    handle(choice);
                } catch (BankException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu(){
        System.out.println();
        System.out.println("--- Customers ---");
        System.out.println(" 1. Add customer");
        System.out.println(" 2. List customers");
        System.out.println(" 3. Rename customer");
        System.out.println(" 4. Delete customer");
        System.out.println("--- Accounts ---");
        System.out.println(" 5. Open checking account");
        System.out.println(" 6. Open savings account");
        System.out.println(" 7. List all accounts");
        System.out.println(" 8. List accounts of a customer");
        System.out.println(" 9. Close account");
        System.out.println("--- Operations ---");
        System.out.println("10. Deposit");
        System.out.println("11. Withdraw");
        System.out.println("12. Transfer");
        System.out.println("13. Add interest");
        System.out.println("14. Account history");
        System.out.println(" 0. Exit");
    }

    private void handle(int choice) throws BankException {
        switch (choice) {
            case 1 -> addCustomer();
            case 2 -> listCustomers();
            case 3 -> renameCustomer();
            case 4 -> deleteCustomer();
            case 5 -> openCheckingAccount();
            case 6 -> openSavingsAccount();
            case 7 -> listAccounts();
            case 8 -> listAccountsOfCustomer();
            case 9 -> closeAccount();
            case 10 -> deposit();
            case 11 -> withdraw();
            case 12 -> transfer();
            case 13 -> addInterest();
            case 14 -> showHistory();
            default -> System.out.println("Unknown choice: " + choice);
        }
    }


    private void addCustomer() throws BankException {
        String name = readText("Name: ");
        Customer customer = bank.addCustomer(name);
        System.out.println("Created: " + customer);
    }

    private void listCustomers() {
        List<Customer> customers = bank.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers yet.");
        }
        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    private void renameCustomer() throws BankException {
        int id = readInt("Customer id: ");
        String name = readText("New name: ");
        bank.renameCustomer(id, name);
        System.out.println("Renamed: " + bank.findCustomer(id));
    }

    private void deleteCustomer() throws BankException {
        int id = readInt("Customer id: ");
        bank.deleteCustomer(id);
        System.out.println("Customer " + id + " deleted.");
    }

    private void openCheckingAccount() throws BankException {
        int id = readInt("Customer id: ");
        Customer owner = bank.findCustomer(id);
        Account account = bank.openCheckingAccount(owner);
        System.out.println("Opened: " + account);
    }

    private void openSavingsAccount() throws BankException {
        int id = readInt("Customer id: ");
        Customer owner = bank.findCustomer(id);
        double rate = readDouble("Interest rate (example 0.02 for 2%): ");
        Account account = bank.openSavingsAccount(owner, rate);
        System.out.println("Opened: " + account);
    }

    private void listAccounts() {
        List<Account> accounts = bank.getAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No accounts yet.");
        }
        for (Account account : accounts) {
            System.out.println(account);
        }
    }

    private void listAccountsOfCustomer() throws BankException {
        int id = readInt("Customer id: ");
        List<Account> accounts = bank.getAccountsOf(id);
        if (accounts.isEmpty()) {
            System.out.println("This customer has no accounts.");
        }
        for (Account account : accounts) {
            System.out.println(account);
        }
    }

    private void closeAccount() throws BankException {
        int number = readInt("Account number: ");
        bank.closeAccount(number);
        System.out.println("Account " + number + " closed.");
    }

    private void deposit() throws BankException {
        int number = readInt("Account number: ");
        double amount = readDouble("Amount: ");
        bank.deposit(number, amount);
        System.out.println("Done: " + bank.findAccount(number));
    }


    private void withdraw() throws BankException {
        int number = readInt("Account number: ");
        double amount = readDouble("Amount: ");
        bank.withdraw(number, amount);
        System.out.println("Done: " + bank.findAccount(number));
    }

    private void transfer() throws BankException {
        int from = readInt("From account: ");
        int to = readInt("To account: ");
        double amount = readDouble("Amount: ");
        bank.transfer(from, to, amount);
        System.out.println("Done: " + bank.findAccount(from));
        System.out.println("      " + bank.findAccount(to));
    }

    private void addInterest() throws BankException {
        int number = readInt("Account number: ");
        bank.addInterest(number);
        System.out.println("Done: " + bank.findAccount(number));
    }

    private void showHistory() throws BankException {
        int number = readInt("Account number: ");
        List<Transaction> history = bank.getHistory(number);
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
        }
        for (Transaction transaction : history) {
            System.out.println(transaction);
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            String text = readText(prompt);
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("'" + text + "' is not a whole number, try again.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            String text = readText(prompt);
            try {
                double value = Double.parseDouble(text);
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println("'" + text + "' is not a valid number, try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("'" + text + "' is not a number, try again.");
            }
        }
    }

}
