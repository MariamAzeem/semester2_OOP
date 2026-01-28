class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String msg){
        super(msg);
        System.out.println ("Your balance is insufficient");
    }
}
class BankAccount{
    private double balance;
    BankAccount(double balance){
        this.balance = balance;
    }
    void withdraw(double amount) throws InsufficientBalanceException {
        if(amount > balance){
            throw new InsufficientBalanceException("Amount is not available");
        }
        else{
            System.out.println("Withdraw Successfull");
        }
    }
}
public class Main{
    public static void main(String [] args){
        BankAccount B = new BankAccount(1000);
        // B.withdraw(500);
        try{
            B.withdraw(2000);
        }
        catch(InsufficientBalanceException e){
            System.out.println(e);
        }
    }
}