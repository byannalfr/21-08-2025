package byannalfr;

public class SavingAccount1 {

    public int deposit;
    public double interestRate = 0.01;
    public String name;
    public int balance;

    public void deposit(int x) {
        balance += x;
    }

    public double calculateInterest() {
        return balance * interestRate;
    }

    public void withdraw(int x) {
        if (x <= balance) {
            balance -= x;
        } else {
            System.out.println("Insufficient funds for withdrawal.");
        }
    }

    public void displayCustomer() {
        System.out.println("Name : "+name);
        System.out.println("Balance : "+ balance);
        System.out.println("Rate : "+ interestRate) ;
    }


}


