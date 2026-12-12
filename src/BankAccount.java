public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;


    public BankAccount(String accountNumber, String ownerName){
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        balance = 0;
    }

    public String getAccountNumber(){
        return accountNumber;
    }
    public String getOwnerName(){
        return ownerName;
    }
    public double getBalance(){
        return balance;
    }

    public boolean deposit (double amount){
        if(amount <= 0){
            System.out.println("Amount must be positive.");
            return false;
        }else{
            balance += amount;
            return true;
        }
    }

    public boolean withdraw (double amount){
        if(amount <= 0){
            System.out.println("Amount must be positive.");
            return false;
        }else if (amount > balance){
            System.out.println("Insufficient funds.");
            return false;
        }else{
            balance -= amount;
            return true;
        }
    }



}
