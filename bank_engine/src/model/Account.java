package model;
import java.time.LocalDate;

public class Account {
    private static long compteur = 10;
    private final long Id;
    public Customer owner;
    public double balance;
    public LocalDate CreDate;
    public boolean status;
    public LocalDate frozenUntil;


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
    public long getId(){
        return this.Id;

    }
    public Customer getOwner(){
        return this.owner;
    }
    public double getBalance(){
        return this.balance;
    }
    public LocalDate getCredate(){
        return this.CreDate;
    }
    public void setOwner(Customer owner){
        this.owner = owner;
    }
    public void setBalance(double balance ){
        this.balance = balance;

    }
    public void setCredate(LocalDate CreDate){
        this.CreDate = CreDate;
    }
    public void diposite(long amount){
        if(amount>0){
            balance = balance +amount;
        }
        
    }
    public void  withdraw(long amount){
        if(balance -amount >= 0){
            balance = balance - amount;
        }else{
            System.out.print("The amount insuffisante or invalid !");
        }
    }
    public void close(){
        if (status == true){
            status = false;
        }
    }
    public void active(){
        if (status == false){
            status = true;
            frozenUntil = null;
        }
    }
    public void freeze(LocalDate toDate){
        if(toDate != null || toDate.isAfter(LocalDate.now())){
            this.frozenUntil = toDate;
        }
    }
    public boolean  isActive(){
        if(this.status == false|| this.frozenUntil == null){
            return true;
        }else{
            return false;
        }
    }
    public double applyinterest(float rate){
        return balance - balance*(rate/100);
    }
}
