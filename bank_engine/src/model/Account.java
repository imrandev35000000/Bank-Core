package model;
import java.util.Date;
public class Account {
    private static long compteur ;
    private final long Id;
    public Customer owner;
    public double balance;
    public Date CreDate;
    compteur =10;


    public Account(long Id,Customer owner,double balance,Date CreDte){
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
    public Date getCredate(){
        return this.CreDate;
    }
    public void setOwner(Customer owner){
        this.owner = owner;
    }
    public void setBalance(double balance ){
        this.balance = balance;

    }
    public void setCredate(Date CreDate){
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


}
