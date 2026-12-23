package mapsandsets.phonebook;
import java.util.Map;
import java.util.HashMap;

public class PhoneBookMain {
    public static void main(String[] args){
        Map<String, String> phones = new HashMap<>();
        phones.put("jango", "4865435");
        phones.put("kolum", "83164");
        phones.put("wudgcjv", "129374");
        System.out.println(phones.get("jango"));
        phones.put("kolum", "0978799");
        System.out.println(phones.getOrDefault("Bob", "unknown"));
        phones.remove("jango");
        System.out.println(phones.size());

        for(Map.Entry<String, String> e : phones.entrySet()){
            System.out.println(e.getKey() +": " + e.getValue());
        }
    }
}
