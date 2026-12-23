package mapsandsets.inventory;

import java.util.Map;

public class inventoryMain {
    public static void main(String[] args) {
        Inventory inv = new Inventory();

        // 1. Adding: the amounts should add up
        inv.add("apple", 5);
        inv.add("apple", 3);
        inv.add("bread", 2);
        System.out.println("apple after adding 5 + 3: " + inv.getAmount("apple") + " (expected 8)");
        System.out.println("bread: " + inv.getAmount("bread") + " (expected 2)");

        // 2. Invalid amounts should be ignored
        inv.add("milk", 0);
        inv.add("milk", -4);
        System.out.println("milk after adding 0 and -4: " + inv.getAmount("milk") + " (expected 0)");

        // 3. Removing more than we have should fail and change nothing
        boolean tooMuch = inv.remove("apple", 10);
        System.out.println("remove 10 apples: " + tooMuch + " (expected false)");
        System.out.println("apple still: " + inv.getAmount("apple") + " (expected 8)");

        // 4. Removing part of the stock
        boolean some = inv.remove("apple", 3);
        System.out.println("remove 3 apples: " + some + " (expected true), apple now: "
                + inv.getAmount("apple") + " (expected 5)");

        // 5. Removing everything should take the item out of the map
        boolean all = inv.remove("apple", 5);
        System.out.println("remove the last 5 apples: " + all + " (expected true)");
        System.out.println("apple still a key? " + inv.getStock().containsKey("apple") + " (expected false)");

        // 6. Removing an item that never existed
        System.out.println("remove 1 cake: " + inv.remove("cake", 1) + " (expected false)");

        // 7. Unknown item
        System.out.println("milk amount: " + inv.getAmount("milk") + " (expected 0)");

        // 8. Print the whole stock with entrySet
        inv.add("tea", 4);
        System.out.println("Stock:");
        for (Map.Entry<String, Integer> e : inv.getStock().entrySet()) {
            System.out.println("  " + e.getKey() + ": " + e.getValue());
        }

        // 9. LAST: getStock() returns a read-only copy, so this line should crash
        //    with UnsupportedOperationException. Nothing after it runs.
        System.out.println("Trying to change the copy...");
        inv.getStock().put("hack", 100);
        System.out.println("If you see this, getStock() is NOT read-only");
    }
}