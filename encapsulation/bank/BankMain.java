package encapsulation.bank;

public class BankMain {
    public static void main(String[] args) {
        BankAccount first = new BankAccount("Bivol", 10000000);
        BankAccount second = new BankAccount("Arthur", 2300000);
        BankAccount third = new BankAccount("Adrien", 980000);
        second.deposit(23000);
        first.deposit(900000);
        third.withdraw(10000000);
        
        //second.balance = 100;

        System.out.println(first);
        System.out.println(second);
        System.out.println(third);


        BankAccount fourth = new BankAccount("Nobody", -500);  // negative start → $0.00
        first.withdraw(6000);                                  // above MAX_WITHDRAW → rejected
        first.setOwner("");                                    // rejected, the name stays Bivol

        System.out.println(first.getAccountNumber());          // ACC-1
        System.out.println(fourth.getAccountNumber());         // ACC-4
        System.out.println("Total: " + BankAccount.getTotalAccounts());   // 4

    }
}