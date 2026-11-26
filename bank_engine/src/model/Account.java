package model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import exception.InsufficientFundsException;
import model.enums.AccountStatus;
import model.enums.AccountType;

public abstract class Account {
    private static long compteur = 10;

    private final long id;
    private final Customer owner;
    private BigDecimal balance;
    private final LocalDateTime createdAt;
    private AccountStatus status;

    protected Account(Customer owner) {
        if (owner == null) {
            throw new IllegalArgumentException("Owner is required");
        }

        compteur++;
        this.id = compteur;
        this.owner = owner;
        this.balance = BigDecimal.ZERO;
        this.createdAt = LocalDateTime.now();
        this.status = AccountStatus.ACTIVE;
    }

    public long getId() {
        return id;
    }

    public Customer getOwner() {
        return owner;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void deposit(BigDecimal amount) {
        checkActive();
        checkPositive(amount);
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        checkActive();
        checkPositive(amount);
        if (!canWithdraw(amount)) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        balance = balance.subtract(amount);
    }

    public void close() {
        status = AccountStatus.CLOSED;
    }

    public void activate() {
        status = AccountStatus.ACTIVE;
    }

    public void freeze() {
        status = AccountStatus.FROZEN;
    }

    // Subclasses override this to change the withdrawal rule (e.g. overdraft)
    protected boolean canWithdraw(BigDecimal amount) {
        return balance.compareTo(amount) >= 0;
    }

    private void checkActive() {
        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account is not active");
        }
    }

    private static void checkPositive(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public abstract AccountType getType();
}
