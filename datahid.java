class BankAccount{
    private Double balance;

    public double getBalance(){
        return balance;
    }


    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
        }
        else{
            System.out.println("Enter a valid amount");
        }
    }

    public void withdraw(double amt){
        if(amt>0 && amt<=balance){
            balance-=amt;
        }
        else{
            System.out.println("Invalid amount");
        }
    }
}

public class datahid{
    public static void main(String [] args){

    }
}












