package enumsandrecords.records;

public class RecordMain {
    public static void main(String[] args){
        Point a = new Point(0, 0);
        Point b = new Point(3, 4);
        //a.x = 6;
        //x = a.getX();

        System.out.println(b);
        System.out.println(a);

        System.out.println(a.distanceTo(b));

        Point moved = a.moveBy(4,5);
        System.out.println(a);
        System.out.println(moved);

        System.out.println(new Point(1,2).equals(new Point(1,2)));

        System.out.println(a == new Point(0, 0));

        Product[] arr = {new Product("chua", -1, 3), 
        new Product("ch", 88, 34), 
        new Product("gu", 9, 90)};
    
        for(Product c : arr){
            System.out.println(c);
        }

        new Product(null, 89, 0);
        


    }
}
