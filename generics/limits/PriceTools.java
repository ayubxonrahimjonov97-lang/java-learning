package generics.limits;
import java.util.List;



public class PriceTools {
    public static<T extends Priced> double total(List<T> list){
        double count = 0;
        for(T item : list){
            count += item.price();
        }
        return count;
    } 

    public static<T extends Priced> T mostExpensive(List<T> list){
        if(list.isEmpty()){
            throw new IllegalArgumentException("List is empty");
        }

        T mostExpensive = list.get(0);
        for(T item : list){
            if(item.price() > mostExpensive.price()){
                mostExpensive = item;
            }
        }
        return mostExpensive;
    }

    public static void printPrices(List<? extends Priced> list){
        for (Priced item : list) {
            System.out.println(item.price());
        }
    }
}
