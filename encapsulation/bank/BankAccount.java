package encapsulation.bank;

public class BankAccount {

    public static final double MAX_WITHDRAW = 5000;


    private String owner;
    private double balance;
    private static int totalAccounts = 0;
    private final String accountNumber;

    BankAccount(String owner, double initialBalance){
        setOwner(owner);
        balance = Math.max(0, initialBalance);
        totalAccounts++;
        accountNumber = "ACC-" + totalAccounts;
    }

    public void setOwner(String owner){
        if(owner == null || owner.isBlank()){
            System.out.println("Name cannot be empty");
            return;
        }
        this.owner = owner;
    }
    public String getOwner(){
        return owner;
    }
    public double getBalance(){
        return balance;
    }
    public String getAccountNumber(){
        return accountNumber;
    }

    BankAccount(String owner){
        this(owner, 0.0);
    }
    public static int getTotalAccounts() {     // static, because it belongs to the class
        return totalAccounts;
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
        if(amount > MAX_WITHDRAW){
            System.out.println("Withdraw unsuccessful: max is " + MAX_WITHDRAW);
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