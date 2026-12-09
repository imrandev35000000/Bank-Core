package service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import exception.InvalidTransactionException;
import model.Account;
import model.Transaction;
import model.enums.TransactionType;
import repository.TransactionRepository;
import util.IdGenerator;
import util.Money;


public class TransactionService {

    private final AccountService accountService;
    private final TransactionRepository transactionRepository;

    public TransactionService(AccountService accountService, TransactionRepository transactionRepository){
        this.accountService = Objects.requireNonNull(accountService);
        this.transactionRepository = Objects.requireNonNull(transactionRepository);
    }
    
    public Transaction deposit(String accountNumber, BigDecimal amount) {
        BigDecimal value = validateAmount(amount);
        Account account = accountService.getAccount(accountNumber);
        requireActive(account);

        account.deposit(value);

        return record(TransactionType.DEPOSIT, value, null, accountNumber);
    }

    public Transaction withdraw(String accountNumber, BigDecimal amount) {
        BigDecimal value = validateAmount(amount);
        Account account = accountService.getAccount(accountNumber);
        requireActive(account);

        account.withdraw(value);

        return record(TransactionType.WITHDRAWAL, value, accountNumber, null);
    }

    public Transaction transfer(String sourceNumber, String destinationNumber, BigDecimal amount){
        BigDecimal value = validateAmount(amount);
        if (sourceNumber == null || destinationNumber == null) {
            throw new InvalidTransactionException("Source and destination accounts are required");
        }
        if (sourceNumber.equals(destinationNumber)) {
            throw new InvalidTransactionException("Source and destination accounts must be different");
        }

        Account source = accountService.getAccount(sourceNumber);
        Account destination = accountService.getAccount(destinationNumber);
        requireActive(source);
        requireActive(destination);


        source.withdraw(value);
        try{
            destination.deposit(value);
        } catch (RuntimeException e){
            source.deposit(value);
            throw e;
        }

        return record(TransactionType.TRANSFER, value, sourceNumber, destinationNumber);
    }

    public List<Transaction> getHistory(String accountNumber) {
        accountService.getAccount(accountNumber);
        return  transactionRepository.findByAccount(accountNumber);
    }

    public Optional<Transaction> findTransaction(long id) {
        return transactionRepository.findById(id);
    }

    public List<Transaction> getAllTransactions(){
        return transactionRepository.findAll();
    }

    private BigDecimal validateAmount(BigDecimal amount) {
        try {
            return Money.requirePositive(amount);
        } catch (IllegalArgumentException e) {
            throw new  InvalidTransactionException(e.getMessage());
        }
    }

    private static void requireActive(Account account) {
        if (!account.isActive()) {
            throw new  InvalidTransactionException(
                "Account" + account.getAccountNumber() + " is " + account.getStatus());
            
        }
    }

    private Transaction record(TransactionType type, BigDecimal amount, String  source, String destination){
        Transaction transaction = new Transaction(IdGenerator.nextTransactionId(), type, amount, LocalDateTime.now(), source, destination);
        transactionRepository.add(transaction);
        return transaction;
    }
}
