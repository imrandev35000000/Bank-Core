package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import model.Account;
import model.Customer;
import model.Transaction;

public class BankDatabase {

    private String url;
    private String user;
    private String password;

    public BankDatabase(String databaseName, String user, String password) {
        this.url = "jdbc:mysql://localhost:3306/" + databaseName
                + "?createDatabaseIfNotExist=true";
        this.user = user;
        this.password = password;
    }

    public void saveAll(List<Customer> customers, List<Account> accounts,
            List<Transaction> transactions) throws SQLException {
        Connection connection = DriverManager.getConnection(url, user, password);

        createTables(connection);
        saveCustomers(connection, customers);
        saveAccounts(connection, accounts);
        saveTransactions(connection, transactions);

        connection.close();
    }

    private void createTables(Connection connection) throws SQLException {
        Statement statement = connection.createStatement();

        statement.execute("CREATE TABLE IF NOT EXISTS customers ("
                + "id INT PRIMARY KEY, "
                + "name VARCHAR(100))");

        statement.execute("CREATE TABLE IF NOT EXISTS accounts ("
                + "number INT PRIMARY KEY, "
                + "type VARCHAR(20), "
                + "owner_id INT, "
                + "balance DOUBLE, "
                + "closed BOOLEAN)");

        statement.execute("CREATE TABLE IF NOT EXISTS transactions ("
                + "id INT PRIMARY KEY, "
                + "type VARCHAR(20), "
                + "amount DOUBLE, "
                + "from_account INT, "
                + "to_account INT)");

        statement.close();
    }

    private void saveCustomers(Connection connection, List<Customer> customers) throws SQLException {
        PreparedStatement statement = connection.prepareStatement(
                "REPLACE INTO customers VALUES (?, ?)");

        for (Customer customer : customers) {
            statement.setInt(1, customer.getId());
            statement.setString(2, customer.getName());
            statement.executeUpdate();
        }

        statement.close();
    }

    private void saveAccounts(Connection connection, List<Account> accounts) throws SQLException {
        PreparedStatement statement = connection.prepareStatement(
                "REPLACE INTO accounts VALUES (?, ?, ?, ?, ?)");

        for (Account account : accounts) {
            statement.setInt(1, account.getNumber());
            statement.setString(2, account.getType());
            statement.setInt(3, account.getOwner().getId());
            statement.setDouble(4, account.getBalance());
            statement.setBoolean(5, account.isClosed());
            statement.executeUpdate();
        }

        statement.close();
    }

    private void saveTransactions(Connection connection, List<Transaction> transactions) throws SQLException {
        PreparedStatement statement = connection.prepareStatement(
                "REPLACE INTO transactions VALUES (?, ?, ?, ?, ?)");

        for (Transaction transaction : transactions) {
            statement.setInt(1, transaction.getId());
            statement.setString(2, transaction.getType());
            statement.setDouble(3, transaction.getAmount());
            statement.setInt(4, transaction.getFromAccount());
            statement.setInt(5, transaction.getToAccount());
            statement.executeUpdate();
        }

        statement.close();
    }
}
