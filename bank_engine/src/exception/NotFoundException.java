package exception;

public class NotFoundException extends BankException {

    public NotFoundException(String itemName, int id){
        super(itemName + " " + id + " not found");
    }
}
