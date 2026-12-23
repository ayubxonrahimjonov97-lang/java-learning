package generics.limits;

import java.util.List;

public class LimitsMain {
    public static void main(String[] args){
            List<Book> books = List.of(new Book("Java", 30), new Book("SQL", 45), new Book("Git", 20));
            List<Drink> drinks = List.of(new Drink("Tea", 2.5), new Drink("Coffee", 4.5));

            // System.out.println(PriceTools.total(books));
            // System.out.println(PriceTools.total(drinks));
            // System.out.println(PriceTools.mostExpensive(books));
            // System.out.println(PriceTools.mostExpensive(drinks));
            PriceTools.printPrices(books);
            PriceTools.printPrices(drinks);
    }
}
