class BankAccount{
    private  double balance;

    public double getBalance(){
        return balance;
    }
    public void setBalance(double amount){
        if(amount >= 0){
            balance += amount;
        }
        else{
            System.out.println("Invalid balance");
        }
    }
}

public class Main {
    public static void main(String[] args)
    {
        BankAccount account = new BankAccount();
        
        account.setBalance(2000);
        System.out.println("Balance is: "+account.getBalance());

        account.setBalance(-500);
        System.out.println("Balance is: "+account.getBalance());
    }
}
