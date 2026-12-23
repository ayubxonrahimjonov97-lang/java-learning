package mapsandsets.inventory;
import java.util.Map;
import java.util.HashMap;

public class Inventory {
    private final Map<String, Integer> stock  = new HashMap<>();
    public void add(String item, int amount){
        if(amount <= 0){
            return;
        }
        stock.put(item, stock.getOrDefault(item, 0) + amount);
    }

    public boolean remove(String item, int amount){
        if(amount <= 0 || !stock.containsKey(item) || stock.get(item) < amount){
            return false;
        }
        if(stock.get(item) == amount){
            stock.remove(item);
            return true;
        }
        stock.put(item, stock.get(item) - amount);
        return true;
    }

    public int getAmount(String item){
        if(!stock.containsKey(item)){
            return 0;
        }
        return stock.get(item);
    }

    public Map<String, Integer> getStock(){
        return Map.copyOf(stock);
    }

}
