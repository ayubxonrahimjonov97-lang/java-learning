package generics.methods;

import java.util.List;

public class ListMain {
    public static void main(String[] args){
        List<String> words = List.of("tea", "milk", "tea", "bread");
        List<Integer> numbers = List.of(5, 7, 5, 5);

        System.out.println(ListTools.last(words));
        System.out.println(ListTools.last(numbers));
        System.out.println(ListTools.count(words, "tea"));
        System.out.println(ListTools.count(numbers, 5));
    }
}
