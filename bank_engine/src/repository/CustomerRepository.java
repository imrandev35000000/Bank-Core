package repository;

import java.util.*;

import exception.DuplicateCustomerException;
import model.Customer;

public class CustomerRepository {
	
	private final Map<Long, Customer> customers = new HashMap<>();
	
	public void add(Customer customer) {
		Objects.requireNonNull(customer, "customer must not be null");
		if (customers.containsKey(customer.getId())) {
			throw new DuplicateCustomerException(customer.getId());
		}
		customers.put(customer.getId(), customer);
	}
	
	public Optional<Customer> findById(long id){
		return  Optional.ofNullable(customers.get(id));
	}

	public List<Customer> findAll() {
		return List.copyOf(customers.values());
	}

	public boolean existsById(long id) {
		return customers.containsKey(id);
	}

	public boolean deleteById(long id) {
		return customers.remove(id) != null;
	}

	public int count() {
		return customers.size();
	}


}
