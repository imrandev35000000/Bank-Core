import model.Account;
import model.Customer;
import service.Bank;

public class Main {

    public static void main(String[] args) {
        Bank bank = new Bank();

        Customer ali = bank.addCustomer("Ali");
        Customer sara = bank.addCustomer("Sara");
        Account a = bank.openCheckingAccount(ali);
        Account b = bank.openSavingsAccount(sara, 0.02);

        bank.deposit(a.getNumber(), 500);
        bank.withdraw(a.getNumber(), 100);
        bank.transfer(a.getNumber(), b.getNumber(), 150);

        for (Account account : bank.getAccounts()) {
            System.out.println(account);
        }

        try {
            bank.withdraw(a.getNumber(), 1000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}