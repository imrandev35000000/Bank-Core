package exception;

public class DuplicateCustomerException extends RuntimeException{
	
	public DuplicateCustomerException(long customerId) {
		super("A customer with ID " + customerId + " already exists");
	}



}
