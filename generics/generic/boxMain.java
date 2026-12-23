package generics.generic;

public class boxMain {
    public static void main(String[] args){
        Box<String> fah = new Box<>("hello");
        System.out.println(fah.get().length());


        Box<Integer> num = new Box<>(42);
        System.out.println(num.get() + 1);


        Box<String> empty = new Box<>(null);
        System.out.println(empty.isEmpty());

        //Integer n = fah.get();

    }
}
