package enumsandrecords.records;

import java.util.Objects;

public record Product(String name, double price, int quantity){
    public Product{
        Objects.requireNonNull(name, "name cannot be null");
        if(price < 0){
            price = 0;
            System.out.println("price cannot be negative");
        }
        if(quantity < 0){
            quantity = 0;
            System.out.println("quantity cannot be negative");
        }
    }

    public double total(){
        return price * quantity;
    }

    @Override 
    public String toString(){
        return String.format("%s, price: $%.2f, quantity: %d", name, price, quantity);
    }
    
}
