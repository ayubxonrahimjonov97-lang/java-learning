package generics.pair;

public class pairMain {
    public static void main(String[] args){
        Pair<String, Integer> name = new Pair<>("Ali", 25);

        System.out.println(name.first() + " is " + name.second());

        Pair<String, Double> coffee = new Pair<>("coffee", 4.5);
        System.out.println(coffee);

        System.out.println(name.swap());
    }
}
