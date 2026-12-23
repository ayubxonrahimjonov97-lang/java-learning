package interfaces.notifier;
import java.util.Objects;

public class OrderService {
    private final Notifier notifier;

    public OrderService(Notifier notifier){
        this.notifier = Objects.requireNonNull(notifier, "Notifier cannot be null");
    }

    public void placeOrder(String customer, String item){
        System.out.printf("Order placed for %s: %s%n", customer, item);
        notifier.send(customer, "Your order for " + item + " has been placed successfully.");
    }
    
}
