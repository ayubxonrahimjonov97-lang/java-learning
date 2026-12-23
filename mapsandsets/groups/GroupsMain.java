package mapsandsets.groups;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.ArrayList;

public class GroupsMain {
    public static void main(String[] args){
        String text = "apple banana avocado cherry blueberry apricot coconut";
        String[] fruits = text.split(" ");
        Map<Character, List<String>> order = new TreeMap<>();
        for(String fruit : fruits){
            char letter = fruit.charAt(0);

            if(!order.containsKey(letter)){
                order.put(letter, new ArrayList<>());
            }
            order.get(letter).add(fruit);
        }
        for (Map.Entry<Character, List<String>> e : order.entrySet()) {
           System.out.println(e.getKey() + ": " + e.getValue());
        }


        

    }
}
