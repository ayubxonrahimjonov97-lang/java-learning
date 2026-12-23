package lists.shop;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;




public class Cart {
    private final List<Product> items = new ArrayList<>();

    public void add(Product p){
        items.add(p);
    }

    public void removeByName(String name){
        if (!items.removeIf(n -> n.name().equals(name))) {
             System.out.println(name + " not found");
        }
    }

    public double getTotal(){
        double sum = 0;
        for(Product s : items){
            sum += s.price();
        }
        return sum;
    }

    public Product getMostExpensive(){
        if (items.size() == 0){
            return null;
        }
        Product temp = items.get(0);
        for(Product s : items){
            if(s.price() > temp.price()){
                temp = s;
            }
        }
        return temp;
    }

    public int countByCategory(Category n){
        int count = 0;
        for(Product s : items){
            if(s.category().equals(n)){
                count++;
            }
        }
        return count;
    }

    public List<Product> getItems(){
        return List.copyOf(items);
    }

    public void sortByPrice(){
        items.sort(Comparator.comparing(Product::price));
    }
}
