package interfaces.payments;

public interface Payable{
    double getPaymentAmount();

    default String describe(){
        return String.format("Payment amount: $%.2f", getPaymentAmount());
    }
}
