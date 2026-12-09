package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

import model.enums.TransactionType;

public record Transaction(long id,
                         TransactionType type,
                         BigDecimal amount,
                         LocalDateTime timestamp,
                         String sourceAccount,
                         String destinationAccount) {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public Transaction {
        if (id <= 0) {
            throw new IllegalArgumentException("Transaction ID doit etre positive");
        }
        Objects.requireNonNull(type, "type is required");
        Objects.requireNonNull(timestamp, "timestamp is required");
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Transaction amount must be positive");            
        }

        switch (type) {
            case DEPOSIT -> {
                if (sourceAccount != null || destinationAccount == null) {
                    throw new IllegalArgumentException("le deposite doit avoir une destination seule") ;                   
                }
            }

            case WITHDRAWAL -> {
                if (sourceAccount == null || destinationAccount != null) {
                    throw new IllegalArgumentException("A withdrawal needs a source account only");
                }
            }

            case TRANSFER -> {
                if (sourceAccount == null || destinationAccount == null) {
                    throw new IllegalArgumentException("A transfer needs a source and a destination account");
                }
                if (sourceAccount.equals(destinationAccount)) {
                    throw new IllegalArgumentException("A transfer needs two different accounts");                }
            }
        }

    }



public boolean involves(String accountNumber) {
    return accountNumber.equals(sourceAccount) || accountNumber.equals(destinationAccount);
}

@Override 
public String toString() {
    String route = switch (type) {
        case DEPOSIT -> "->" +destinationAccount;
        case WITHDRAWAL -> sourceAccount + "->";
        case TRANSFER -> sourceAccount + "->" + destinationAccount;
    };

        return "#" + id + " " + timestamp.format(FORMAT) + " " + type + " " + amount + " MAD " + route;
}

}