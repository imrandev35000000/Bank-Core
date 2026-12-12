import exception.BankException;
import model.Account;
import model.Customer;
import model.InterestBearing;
import service.Bank;

public class Main {

    public static void main(String[] args) throws BankException {
        Bank bank = new Bank();

        Customer ali = bank.addCustomer("Ali");
        Account checking = bank.openCheckingAccount(ali);
        Account savings = bank.openSavingsAccount(ali, 0.02);

        bank.deposit(checking.getNumber(), 1000);
        bank.deposit(savings.getNumber(), 1000);

        // 1. Which accounts earn interest? (instanceof + cast)
        for (Account account : bank.getAccounts()) {
            if (account instanceof InterestBearing) {
                InterestBearing interestAccount = (InterestBearing) account;
                System.out.println(account.getType() + " " + account.getNumber()
                        + " will earn " + interestAccount.calculateInterest() + " MAD");
            } else {
                System.out.println(account.getType() + " " + account.getNumber() + " does not earn interest");
            }
        }

        // 2. Add interest to the savings account
        bank.addInterest(savings.getNumber());

        // 3. A checking account is refused
        try {
            bank.addInterest(checking.getNumber());
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }

        for (Account account : bank.getAccounts()) {
            System.out.println(account);
        }
    }
}