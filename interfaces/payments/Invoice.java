package interfaces.payments;

public class Invoice implements Payable{
    private String part;
    private int quantity;
    private double pricePerItem;

    public Invoice(String part, int quantity, double pricePerItem){
        if(quantity < 0){
            System.out.println("Quantity cannot be negative. Setting quantity to 0.");
            this.quantity = 0;
        }
        else{
            this.quantity = quantity;
        }
        if(pricePerItem < 0){
            System.out.println("Price per item cannot be negative. Setting price per item to 0.");
            this.pricePerItem = 0;
        }
        else{
            this.pricePerItem = pricePerItem;
        }
        this.part = part;
    }
    @Override 
    public double getPaymentAmount(){
        return quantity * pricePerItem;
    }

    @Override 
    public String toString(){
        return String.format("Invoice: %s, Quantity: %d, Price per item: $%.2f", part, quantity, pricePerItem);
    }

    public String getPart() {
        return part;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerItem() {
        return pricePerItem;
    }
}
