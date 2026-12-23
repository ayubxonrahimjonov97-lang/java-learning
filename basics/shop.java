public class shop{
    public static void main(String[] args){
        String itemName = "Claude";
        double price = 12.50;
        int quantity = 19;
        final double TAXRATE = 0.12;
        int needbox = quantity / 4 + quantity % 4;
        System.out.println("Item: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Tax: " + TAXRATE);
        System.out.println("Boxes needed: " + needbox);
    }
}