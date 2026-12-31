import exception.BankException;
import service.Bank;
import ui.ConsoleMenu;

public class Main {

    public static void main(String[] args) throws BankException {
        Bank bank = new Bank();
        ConsoleMenu menu = new ConsoleMenu(bank);
        menu.start();
    }
}