package objects.bank;

public class BankAccount {
    String owner;
    double balance;
    static int totalAccounts = 0;

    BankAccount(String owner, double initialBalance){
        this.owner = owner;
        balance = initialBalance;
        totalAccounts++;
    }

    BankAccount(String owner){
        this(owner, 0.0);
    }

    boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected!");
            return false;
        }
        balance += amount;
        return true;
    }

    boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw rejected: amount must be positive");
            return false;
        }
        if (amount > balance) {
            System.out.println("Withdraw unsuccessful: not enough balance");
            return false;
        }
        balance -= amount;
        return true;
    }

    boolean transfer(BankAccount to, double amount) {
        if (withdraw(amount)) {      // all the checks happen inside withdraw
            to.deposit(amount);
            System.out.println("Transfer successful!");
            return true;
        }
        return false;
    }

    @Override
    public String toString(){
        return String.format("%s: $%.2f", owner, balance);
    }



}
