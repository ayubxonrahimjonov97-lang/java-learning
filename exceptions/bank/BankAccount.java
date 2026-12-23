package exceptions.bank;

public class BankAccount {
    private double balance;

    public BankAccount(double balance){
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Deposit must be positive!");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException{
        if(amount <= 0){
            throw new IllegalArgumentException("Withdrawal must be positive");
        }
        if(amount > balance){
            throw new InsufficientFundsException("Not enough money. Balance is " + balance);
        }
        else{
            this.balance -= amount;
        }
    }

    public double getBalance(){
        return this.balance;
    }

}
