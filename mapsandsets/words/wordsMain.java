package mapsandsets.words;

import java.util.HashMap;
import java.util.Map;

public class wordsMain {
    public static void main(String[] args){
        Map<String, Integer> counts = new HashMap<>();
        String text = "the cat and the dog and the bird";
        String[] words = text.split(" ");


        String best = null;
        int bestCount = 0;
        for(String w : words){
            int sofar = counts.getOrDefault(w, 0);
            counts.put(w, sofar + 1);
        }
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            System.out.println(e.getKey() + ": " + e.getValue());
            
            if (e.getValue() > bestCount) {      // is this word's count bigger than the best so far?
                bestCount = e.getValue();
                best = e.getKey();
            }

        }
        System.out.println("Most frequent: " + best + " (" + bestCount + ")");
    }
}
