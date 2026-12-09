package repository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import model.Transaction;

public class TransactionRepository {
    

    private final Map<Long, Transaction> transactions = new LinkedHashMap<>();

    public void add(Transaction transaction) {
        Objects.requireNonNull(transaction, "transaction must not be null");
        if (transactions.containsKey(transaction.id())) {
            throw new IllegalArgumentException("transaction " +transaction.id()+ " already exists");
        }
        transactions.put(transaction.id(), transaction);
    }

    public Optional<Transaction> findById(long id){
        return Optional.ofNullable(transactions.get(id));
    }

    public List<Transaction> findAll() {
        return List.copyOf(transactions.values());
    }

    public List<Transaction> findByAccount(String accountNumber){
        return transactions.values().stream()
                .filter(transaction -> transaction.involves(accountNumber))
                .toList();

    }

    public int count() {
        return transactions.size();
    }
}
