package controlflow;
import java.util.Scanner;

public class checkout {
    public static void main(String[] args) {
        double subtotal = 0;
        int items = 0;
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("Item (or done): ");
            String item = input.nextLine();
            if (item.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Price: ");
            while (!input.hasNextDouble()) {
                input.nextLine();
                System.out.print("Please enter a number. Price: ");
            }
            double price = input.nextDouble();
            input.nextLine();

            System.out.print("Quantity: ");
            while (!input.hasNextInt()) {
                input.nextLine();
                System.out.print("Please enter a whole number. Quantity: ");
            }
            int quantity = input.nextInt();
            input.nextLine();

            subtotal += price * quantity;
            items++;
        }
        input.close();

        System.out.println("-------------------------------");
        System.out.printf("Items: %d%n", items);
        System.out.printf("Subtotal: $%.2f%n", subtotal);

        double total = subtotal;
        if (subtotal >= 50) {
            double discount = 0.1 * subtotal;
            System.out.printf("Discount 10%%: -$%.2f%n", discount);
            total -= discount;
        }
        System.out.printf("Total: $%.2f%n", total);
    }
}
