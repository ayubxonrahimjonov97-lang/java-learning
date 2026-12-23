import java.util.Scanner;
public class cashier{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Item name: ");
        String itemName = input.nextLine();
        
        System.out.print("Price: ");
        double price = input.nextDouble(); input.nextLine();

        System.out.print("Quantity: ");
        int quantity = input.nextInt();
        input.close();
        double subtotal = (price * quantity);
        final double TAXRATE = 0.12;
        double tax = subtotal * TAXRATE;
        int boxneed = (quantity + 3) / 4; // Round up to nearest multiple of 4

        System.out.println("-------------------------------");
        System.out.printf("%s x %s%n", itemName, quantity);
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Tax(12%%): $%.2f%n", tax);
        System.out.printf("Total: $%.2f%n", (subtotal + tax));
        System.out.println("Boxes needed (4 per box): " + boxneed);
    }
}


