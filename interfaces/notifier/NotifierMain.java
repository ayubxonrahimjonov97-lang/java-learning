package interfaces.notifier;

public class NotifierMain {
    public static void main(String[] args){

        OrderService orderService = new OrderService(new EmailNotifier());
        orderService.placeOrder("Alice", "Laptop");

        OrderService orderService2 = new OrderService(new SmsNotifier());
        orderService2.placeOrder("Bob", "Gloves");


        FakeNotifier fakeNotifier = new FakeNotifier();
        OrderService orderService3 = new OrderService(fakeNotifier);
        orderService3.placeOrder("Charlie", "Shoes");
        orderService3.placeOrder("David", "Hat");
        orderService3.placeOrder("Eve", "Jacket");
        System.out.println("Fake notifier count: " + fakeNotifier.getCount());
    }
}
