package mapsandsets.letters;

import java.util.HashMap;
import java.util.Map;

    public class LetterMain {

    static Map<Character, Integer> countLetters(String s){
        Map<Character, Integer> counts = new HashMap<>();
        for(char c : s.toCharArray()){
            if(!Character.isLetter(c)){
                continue;
            }
            char l = Character.toLowerCase(c);
            counts.put(l, counts.getOrDefault(c, 0) + 1);
        }
        return counts;
    }
    public static void main(String[] args){
        System.out.println(countLetters("Hello, World!"));
        System.out.println(countLetters(""));      
        System.out.println(countLetters("123 !!"));  

    }
}
