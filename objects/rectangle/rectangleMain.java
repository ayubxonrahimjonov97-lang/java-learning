package objects.rectangle;

public class rectangleMain {
    public static void main(String[] args){
        rectangle a = new rectangle( 20, 3.5);
        rectangle b = new rectangle( 2, 12);

        System.out.println(a);
        System.out.println(b);
        b.scale(9);

        System.out.println(a);
        System.out.println(b);

    }
    
}
