package objects.bank;

public class BankMain {
    public static void main(String[] args) {
        BankAccount first = new BankAccount("Bivol", 10000000);
        BankAccount second = new BankAccount("Arthur", 2300000);
        BankAccount third = new BankAccount("Adrien", 980000);
        second.deposit(23000);
        first.deposit(900000);
        third.withdraw(10000000);

        System.out.println(first);
        System.out.println(second);
        System.out.println(third);

    }
}
