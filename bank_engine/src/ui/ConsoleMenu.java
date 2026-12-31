package ui;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import javafx.application.Application;

import exception.BankException;
import model.Account;
import model.Customer;
import repository.BankDatabase;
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
        System.out.println(" 1. Add customer");
        System.out.println(" 2. List customers");
        System.out.println(" 3. Open checking account");
        System.out.println(" 4. Open savings account");
        System.out.println(" 5. List accounts");
        System.out.println(" 6. Deposit");
        System.out.println(" 7. Withdraw");
        System.out.println(" 8. Transfer");
        System.out.println(" 9. Add interest");
        System.out.println("10. Save transactions in a file");
        System.out.println("11. Save everything in the database");
        System.out.println("12. Open the graphical interface");
        System.out.println(" 0. Exit");
    }

    private void handle(int choice) throws BankException {
        switch (choice) {
            case 1 -> addCustomer();
            case 2 -> listCustomers();
            case 3 -> openCheckingAccount();
            case 4 -> openSavingsAccount();
            case 5 -> listAccounts();
            case 6 -> deposit();
            case 7 -> withdraw();
            case 8 -> transfer();
            case 9 -> addInterest();
            case 10 -> saveTransactions();
            case 11 -> saveInDatabase();
            case 12 -> openGraphicalInterface();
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

    private void saveTransactions() {
        String fileName = readText("File name (example transactions.txt): ");
        try {
            bank.saveTransactionsToFile(fileName);
            System.out.println("Saved " + bank.getAllTransactions().size() + " transaction(s) in " + fileName);
        } catch (IOException e) {
            System.out.println("Error: cannot write the file (" + e.getMessage() + ")");
        }
    }

    private void saveInDatabase() {
        String databaseName = "java_bank";
        String user = "java_bank_admin";
        String password = "java_bank_admin_password";
        BankDatabase database = new BankDatabase(databaseName, user, password);
        try {
            database.saveAll(bank.getAllCustomers(), bank.getAccounts(), bank.getAllTransactions());
            System.out.println("Saved " + bank.getAllCustomers().size() + " customer(s), "
                    + bank.getAccounts().size() + " account(s) and "
                    + bank.getAllTransactions().size() + " transaction(s) in the database " + databaseName);
        } catch (SQLException e) {
            System.out.println("Error: cannot save in the database (" + e.getMessage() + ")");
        }
    }

    private void openGraphicalInterface() {
        System.out.println("Opening the window... close it to come back to this menu.");
        BankApp.setBank(bank);
        try {
            Application.launch(BankApp.class);
        } catch (IllegalStateException e) {
            System.out.println("The window can only be opened once per run. Restart the program to open it again.");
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
