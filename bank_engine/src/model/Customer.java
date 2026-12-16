package model;

import exception.InvalidDataException;

public class Customer implements Identifiable {

    private int id;
    private String name;

    public Customer(int id, String name) throws InvalidDataException {
        if (id <= 0) {
            throw new InvalidDataException("customer id must be positive");
        }
        this.id = id;
        setName(name);
    }

    @Override
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws InvalidDataException {
        if (name == null || name.isBlank()) {
            throw new InvalidDataException("Customer name is required");
        }
        this.name = name.trim();
    }

    @Override
    public String toString() {
        return "Customer " + id + ": " + name;
    }


    
}