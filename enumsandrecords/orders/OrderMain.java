package enumsandrecords.orders;

public class OrderMain {
    public static void main(String[] args) {
        // 1. Happy path: an order goes all the way to DELIVERED.
        //    The description is printed after each step to see the status change.
        System.out.println("=== Full order ===");
        Order first = new Order("duo", 2100);
        System.out.println(first + " -> " + first.getStatusDescription());
        first.pay();
        System.out.println(first + " -> " + first.getStatusDescription());
        first.ship();
        System.out.println(first + " -> " + first.getStatusDescription());
        first.deliver();
        System.out.println(first + " -> " + first.getStatusDescription());

        // 2. Cancel while NEW: should work (this was broken by the || bug)
        System.out.println("\n=== Cancel a NEW order ===");
        Order can = new Order("Palstine", 3000000);
        can.cancel();
        System.out.println(can + " -> " + can.getStatusDescription());   // expected: [CANCELLED]

        // 3. Cancel while PAID: should also work
        System.out.println("\n=== Cancel a PAID order ===");
        Order paidCancel = new Order("book", 15);
        paidCancel.pay();
        paidCancel.cancel();
        System.out.println(paidCancel);   // expected: [CANCELLED]

        // 4. Edge cases: each of these should print a warning and NOT change the status
        System.out.println("\n=== Edge cases ===");
        Order edge = new Order("dublin", 3);
        edge.ship();      // ship a NEW order -> warning, stays NEW
        edge.pay();
        edge.pay();       // pay twice -> warning, stays PAID
        edge.ship();
        edge.cancel();    // cancel a SHIPPED order -> warning, stays SHIPPED
        System.out.println(edge + " -> " + edge.getStatusDescription());   // expected: [SHIPPED]

        Order cancelled = new Order("pen", 2);
        cancelled.cancel();
        cancelled.pay();  // pay a CANCELLED order -> warning, stays CANCELLED
        System.out.println(cancelled);

        // 5. Negative price -> warning, price becomes 0
        Order bad = new Order("bad", -50);
        System.out.println(bad);
    }
}
