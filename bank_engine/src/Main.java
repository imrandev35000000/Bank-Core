import exception.DuplicateCustomerException;
import model.Customer;
import repository.CustomerRepository;
import util.IdGenerator;

public class Main {

    public  static void  main(String[] args) {
        CustomerRepository repository = new CustomerRepository();

        // 1. Create and store valid customers
        Customer ali = new Customer(IdGenerator.nextCustomerId(), "Ali", "Benali", "  Ali.Benali@Mail.MA ");
        Customer sara = new Customer(IdGenerator.nextCustomerId(), "Sara", "El Amrani", "sara@mail.ma");
        repository.add(ali);
        repository.add(sara);
        System.out.println("Added: " + ali);
        System.out.println("Added: " + sara);  


        // 2. Reject a duplicate ID
        try{
            repository.add(new Customer(ali.getId(), "Other", "Person", "other@mail.ma"));
            System.out.println("FAIL: duplicate was accepted");
        } catch (DuplicateCustomerException e) {
            System.out.println("OK, duplicate refused: " + e.getMessage());
        }

        // 3. Reject invalid data
        expectInvalid("blank first name", () -> new Customer(10, "  ", "X", "x@mail.ma"));
        expectInvalid("null last name", () -> new Customer(10, "X", null, "x@mail.ma"));
        expectInvalid("bad email", () -> new Customer(10, "X", "Y", "not-an-email"));
        expectInvalid("ID 0", () -> new Customer(0, "X", "Y", "x@mail.ma"));
        expectInvalid("setter with blank name", () -> ali.setLastName(""));

    
        // 4. Find by ID
        System.out.println("Find 1: " + repository.findById(1).map(Customer::toString).orElse("not found"));
        System.out.println("Find 99: " + repository.findById(99).map(Customer::toString).orElse("not found"));

        // 5. List all
        System.out.println("All customers: " + repository.findAll());
    
        // 6. The returned list cannot change the repository
        try {
            repository.findAll().clear();
            System.out.println("FAIL: internal collection exposed");
        } catch (UnsupportedOperationException e) {
            System.out.println("OK, findAll() is read-only");
        }

        // 7. Delete
        System.out.println("Delete 2: " + repository.deleteById(2));
        System.out.println("Delete 2 again: " + repository.deleteById(2));
        System.out.println("Exists 2? " + repository.existsById(2));
        System.out.println("Remaining: " + repository.findAll());



    }
    private static void expectInvalid(String label, Runnable action) {
        try {
            action.run();
            System.out.println("FAIL: " + label + " was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("OK, " + label + " refused: " + e.getMessage());
        }
    }

    
}
