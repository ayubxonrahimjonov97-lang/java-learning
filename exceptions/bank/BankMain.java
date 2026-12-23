package exceptions.bank;

public class BankMain {
    public static void main(String[] args){
        BankAccount account = new BankAccount(100);
        System.out.println("Balance: " + account.getBalance());
        try {
             account.deposit(50);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
             account.withdraw(500);
        } catch (InsufficientFundsException e) {
            System.out.println("Sorry, " + e.getMessage());
        }
        catch(IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        try {
             account.deposit(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
             account.withdraw(30);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        catch (InsufficientFundsException e) {
            System.out.println("Sorry, " + e.getMessage());
        }

        try {
             account.withdraw(-5);
        } catch (InsufficientFundsException e) {
            System.out.println("Sorry, " + e.getMessage());
        }
        catch(IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Balance: " + account.getBalance());

    }
}
