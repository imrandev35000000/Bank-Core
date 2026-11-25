package model;
import  java.util.Objects;

public class Customer {
	private final long id;
	private String firstName;
	private String lastName;
	private String email;
	
	public Customer(long id, String firstName, String lastName,String email ) {
		if (id<= 0) {
			throw new IllegalArgumentException("ID must be positive");
			
		}
		this.id = id;
		setFirstName(firstName);
		setLastName(lastName);
		setEmail(email);	
	}
	
	public final Long getId() {
		return id;
	}
	public String getFirstName() {
		return firstName;
	}
	
	public String getLastName() {
		return lastName;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setFirstName(String firstName) {
		if (firstName.equals(null) || firstName.isBlank()) {
			throw new IllegalArgumentException("Invalid first name");
		}
		this.firstName = firstName.trim();
	}
	
	public void setLastName(String lastName) {
		if (lastName == null || lastName.isBlank()) {
			throw new IllegalArgumentException("Invalid last name");
		}
		this.firstName = lastName.trim();
	}
	
	public void setEmail(String email) {
		if (email == null || email.trim().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
			throw new IllegalArgumentException("Invalid email");
			
		}
		this.email = email.trim().toLowerCase();
	}
	
	@Override
	public String toString() {
		return "Customer ID: " + id +
				"\nName: " + this.firstName + " " + lastName +
				"\nEmail: " + email;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		
		if(!(obj instanceof Customer other)) {
			return false;
		}
		
		return id == other.id;
		
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	

}
