package LabPrograms.bankaccount03;
class BankAccount{
    private double balance;
    //setter method

    public void setBalance(double balance) {
        if (balance>=0){
            this.balance=balance;
        }else{
            System.out.println("Negative balance is not allowed");
        }
    }

    public double getBalance() {
        return balance;
    }
}
public class BankAccountEx {
    public static void main(String[] args) {
        BankAccount b1=new BankAccount();
        //setting valid nalance
        b1.setBalance(5000);
        System.out.println("Balance:  "+b1.getBalance());
        //tring to set the negative balance
        b1.setBalance(-2000);
        System.out.println("Balance:  "+b1.getBalance());
        // direct access is not allowed
        //b1.balance=-5000; //compliation error

    }
}
