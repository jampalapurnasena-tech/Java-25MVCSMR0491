package week2;
class bank{
    int amount;
    void deposit(int a){
        this.amount = a;
    }

    void withdraw(int a) {
        if (amount >= a) {
            amount = amount - a;
            System.out.println("Withdrawal successful!");
        }
        else {
            System.out.println("Insufficient Balance!");
        }
    }
    void checkbalance(){
        System.out.println("available balance: " + amount);
    }
}

public class BankExpamle {
    public static void main(String[] args){
        bank obj = new bank();
        obj.deposit(1000);
        obj.withdraw(500);
        obj.checkbalance();
    }
}