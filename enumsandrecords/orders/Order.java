package enumsandrecords.orders;

public class Order {
    // final: item and price are set once in the constructor and never change
    private final String item;
    private final double price;
    // not final: the status changes as the order moves NEW -> PAID -> SHIPPED -> DELIVERED
    private OrderStatus status;

    public Order(String item, double price){
        this.item = item;
        // validation: a negative price makes no sense, so fall back to 0
        if(price < 0){
            System.out.println("Price cannot be negative. Setting price to 0.");
            this.price = 0;
        }
        else{
            this.price = price;
        }
        // every order starts as NEW
        status = OrderStatus.NEW;
    }

    // NEW -> PAID
    public void pay(){
        // enums are compared with == / != (there is only one NEW object)
        if(status != OrderStatus.NEW){
            System.out.println("You can only pay for new orders (status: " + status + ")");
            return;   // stop here: status does not change
        }
        status = OrderStatus.PAID;
    }

    // PAID -> SHIPPED
    public void ship(){
        if(status != OrderStatus.PAID){
            System.out.println("Only paid orders can be shipped (status: " + status + ")");
            return;
        }
        status = OrderStatus.SHIPPED;
    }

    // SHIPPED -> DELIVERED
    public void deliver(){
        if(status != OrderStatus.SHIPPED){
            System.out.println("Order is not shipped yet (status: " + status + ")");
            return;
        }
        status = OrderStatus.DELIVERED;
    }

    // NEW or PAID -> CANCELLED
    public void cancel(){
        // FIX: was ||, which is ALWAYS true (every status is "not NEW" or "not PAID").
        // && means: refuse only if it is not NEW AND also not PAID.
        if(status != OrderStatus.NEW && status != OrderStatus.PAID){
            System.out.println("Only new or paid orders can be cancelled (status: " + status + ")");
            return;
        }
        status = OrderStatus.CANCELLED;
    }

    public OrderStatus getStatus(){
        return status;
    }

    // switch expression: returns a value, so it ends with };
    // inside case we write NEW, not OrderStatus.NEW
    // all 5 values must be covered, or the compiler gives an error
    public String getStatusDescription() {
        return switch (status) {
            case NEW -> "Waiting for payment";
            case PAID -> "Preparing package";
            case SHIPPED -> "On the way";
            case DELIVERED -> "Delivered to customer";
            case CANCELLED -> "Order was cancelled";
        };
    }

    @Override
    public String toString(){
        // FIX: %f printed 6 decimals (2100.000000); %.2f prints 2100.00
        return String.format("%s $%.2f [%s]", item, price, status);
    }
}
