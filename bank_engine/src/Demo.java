import exception.BankException;
import model.Account;
import model.Customer;
import service.Bank;

public class Demo {
    public static void main(String[] args) throws BankException {
        Bank bank = new Bank();
        Customer ali = bank.addCustomer("Ali");
        Customer omar = bank.addCustomer("Omar");
        Customer sara = bank.addCustomer("Sara");

        // 1. One customer can own several accounts
        bank.openCheckingAccount(ali);
        bank.openSavingsAccount(ali, 0.02);
        bank.openCheckingAccount(sara);

        System.out.println("All customers:");
        for (Customer customer : bank.getAllCustomers()) {
            System.out.println("  " + customer);
        }

        System.out.println("Accounts of " + ali.getName() + ":");
        for (Account account : bank.getAccountsOf(ali.getId())) {
            System.out.println("  " + account);
        }

        // 2. Rename
        bank.renameCustomer(sara.getId(), "Sara Benali");
        System.out.println("Renamed: " + bank.findCustomer(sara.getId()));
        try {
            bank.renameCustomer(sara.getId(), "   ");
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 3. Delete
        try {
            bank.deleteCustomer(ali.getId());
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
        bank.deleteCustomer(omar.getId());
        System.out.println("Omar deleted");
        try {
            bank.findCustomer(omar.getId());
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            bank.openCheckingAccount(omar);
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 4. A new customer gets a new id, never a reused one
        Customer youssef = bank.addCustomer("Youssef");
        System.out.println("New: " + youssef);

        System.out.println("All customers:");
        for (Customer customer : bank.getAllCustomers()) {
            System.out.println("  " + customer);
        }
    }
}
