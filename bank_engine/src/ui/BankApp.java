package ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import exception.BankException;
import model.Account;
import model.Customer;
import service.Bank;

public class BankApp extends Application {

    private static Bank bank = new Bank();

    public static void setBank(Bank sharedBank) {
        bank = sharedBank;
    }
    private TextField nameField = new TextField();
    private TextField idField = new TextField();
    private ListView<String> accountList = new ListView<>();
    private Label messageLabel = new Label();

    @Override
    public void start(Stage stage) {
        Button addCustomerButton = new Button("Add customer");
        addCustomerButton.setOnAction(event -> addCustomer());

        Button createAccountButton = new Button("Create account");
        createAccountButton.setOnAction(event -> createAccount());

        Button showAccountsButton = new Button("Show accounts");
        showAccountsButton.setOnAction(event -> showAccounts());

        accountList.setPrefHeight(150);

        VBox root = new VBox();
        root.getChildren().add(new Label("Customer name:"));
        root.getChildren().add(nameField);
        root.getChildren().add(addCustomerButton);
        root.getChildren().add(new Label("Customer id:"));
        root.getChildren().add(idField);
        root.getChildren().add(createAccountButton);
        root.getChildren().add(showAccountsButton);
        root.getChildren().add(accountList);
        root.getChildren().add(messageLabel);

        stage.setTitle("Mini Bank");
        stage.setScene(new Scene(root, 300, 450));
        stage.show();
    }

    private void addCustomer() {
        try {
            Customer customer = bank.addCustomer(nameField.getText());
            nameField.setText("");
            messageLabel.setText("Customer created, id = " + customer.getId());
        } catch (BankException e) {
            messageLabel.setText("Error: " + e.getMessage());
        }
    }

    private void createAccount() {
        try {
            int id = Integer.parseInt(idField.getText());
            Customer customer = bank.findCustomer(id);
            Account account = bank.openCheckingAccount(customer);
            messageLabel.setText("Account " + account.getNumber() + " created");
        } catch (NumberFormatException e) {
            messageLabel.setText("Error: id must be a number");
        } catch (BankException e) {
            messageLabel.setText("Error: " + e.getMessage());
        }
    }

    private void showAccounts() {
        try {
            int id = Integer.parseInt(idField.getText());
            accountList.getItems().clear();
            for (Account account : bank.getAccountsOf(id)) {
                accountList.getItems().add(account.toString());
            }
            messageLabel.setText("");
        } catch (NumberFormatException e) {
            messageLabel.setText("Error: id must be a number");
        } catch (BankException e) {
            messageLabel.setText("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
