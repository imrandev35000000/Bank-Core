package model;
import java.time.LocalDate;
import java.util.Date;

public class Account {
    private static long compteur ;
    private final long Id;
    public Customer owner;
    public double balance;
    public LocalDate CreDate;
    public boolean status;
    compteur =10;


    public Account(long Id,Customer owner,double balance,LocalDate CreDte){
        if(Id < 0 || balance < 0 || CreDate == null || owner == null){
            throw new IllegalArgumentException("Invalid Data Account");
        }else{
            compteur++;
            this.Id = compteur;
            this.owner = owner;
            this.balance = balance ;
            this.CreDate = CreDate ;

        }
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
    public void active(){
        if (status == false){
            status = true;
        }
    }
    public void freeze(LocalDate toDate){
  

    }
    public double applyinterest(float rate){
        return balance - balance*(rate/100);
    }


}
