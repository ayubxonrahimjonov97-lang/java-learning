import java.util.Scanner;
public class cashier2{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Item name: ");
        String itemName = input.nextLine();
        
        System.out.print("Price: ");
        double price = input.nextDouble(); input.nextLine();

        System.out.print("Quantity: ");
        int quantity = input.nextInt();
        if (quantity <= 0){
            System.out.println("Invalid input");
            input.close();
            return;
        }
        System.out.print("Member (Y/N): ");
        String member = input.next();
        boolean memberStatus = member.equalsIgnoreCase("Y");
        double mem = 0;
        double discount = 0;


        input.close();
        double subtotal = (price * quantity);
        
        if(subtotal >= 50){
            discount = 0.1 * subtotal;
        }

        if(memberStatus){
            mem = 0.05 * (subtotal - discount);
        }


        final double TAXRATE = 0.12;
        double tax = (subtotal - discount - mem) * TAXRATE;
        int boxneed = (quantity + 3) / 4; // Round up to nearest multiple of 4

        System.out.println("-------------------------------");
        System.out.printf("%s x %s%n", itemName, quantity);
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        if(subtotal >= 50){
            System.out.printf("Discount: -$%.2f%n", discount);
        }
        if(memberStatus){
            System.out.printf("Member 5%%: -$%.2f%n", mem);
        }
        System.out.printf("Tax(12%%): $%.2f%n", tax);
        System.out.printf("Total: $%.2f%n", (subtotal + tax - discount - mem));
        System.out.println("Boxes needed (4 per box): " + boxneed);
    }
}
