package model;

import exception.BankException;

public interface InterestBearing {

    double calculateInterest();
    void addInterest() throws BankException;
    
} 
