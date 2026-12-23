package lists.shop;

import java.util.List;

public class ShopMain {
    public static void main(String[] args) {
        Cart cart = new Cart();

        // 1. Add 6 products across all 3 categories
        cart.add(new Product("Milk", 1.20, Category.FOOD));
        cart.add(new Product("Bread", 0.80, Category.FOOD));
        cart.add(new Product("Laptop", 999.00, Category.ELECTRONICS));
        cart.add(new Product("Headphones", 59.90, Category.ELECTRONICS));
        cart.add(new Product("T-shirt", 15.00, Category.CLOTHES));
        cart.add(new Product("  Jacket  ", 120.00, Category.CLOTHES));   // extra spaces: strip() removes them

        // Negative price: Product THROWS an exception (your design), so this line would stop the program.
        // Uncomment it to see the error:
        // cart.add(new Product("Broken", -5, Category.FOOD));

        // 2. Print the cart, the total, and the most expensive item
        System.out.println("=== Cart ===");
        printNumbered(cart.getItems());
        System.out.printf("Total: $%.2f%n", cart.getTotal());          // expected: $1195.90
        System.out.println("Most expensive: " + cart.getMostExpensive());

        // 3. Count per category: loop over every value of the enum
        System.out.println("\n=== By category ===");
        for (Category c : Category.values()) {
            System.out.println(c + ": " + cart.countByCategory(c));   // expected: 2 each
        }

        // 4. Sort by price (cheapest first) and print numbered
        System.out.println("\n=== Sorted by price ===");
        cart.sortByPrice();
        printNumbered(cart.getItems());

        // 5. Remove by name: one that exists, one that doesn't
        System.out.println("\n=== Remove ===");
        cart.removeByName("Bread");
        cart.removeByName("Nonexistent");   // should print "not found"
        printNumbered(cart.getItems());

        // 6. Edge case: empty cart -> total 0, most expensive null, no crash
        System.out.println("\n=== Empty cart ===");
        Cart empty = new Cart();
        System.out.printf("Total: $%.2f%n", empty.getTotal());
        System.out.println("Most expensive: " + empty.getMostExpensive());
        System.out.println("FOOD count: " + empty.countByCategory(Category.FOOD));

        // 7. Copy test (LAST, because it crashes):
        // getItems() returns List.copyOf(...), which is read-only
        System.out.println("\n=== Copy test (should crash) ===");
        cart.getItems().add(new Product("Hack", 1, Category.FOOD));
    }

    // helper: print any list of products numbered from 1
    private static void printNumbered(List<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i));
        }
    }
}
