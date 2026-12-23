package generics.box;


import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ObjectBox box = new ObjectBox("hello");
        String s = (String) box.get();
        //Integer n = (Integer) box.get();

        //List<Integer> numbers = new ArrayList<>();
        //numbers.add("hello");

        System.out.println(s.length());
       //System.out.println(n);
    }
}
