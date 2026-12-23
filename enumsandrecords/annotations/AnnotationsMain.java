package enumsandrecords.annotations;

public class AnnotationsMain {
    public static void main(String[] args) {
        // Step 3: @Deprecated
        // Both calls work, but calling area() gives a warning when compiling:
        //   javac -Xlint:deprecation enumsandrecords/annotations/*.java
        Square s = new Square(4);
        System.out.println("getArea(): " + s.getArea());   // 16.0, the new way
        //System.out.println("area():    " + s.area());      // 16.0, the old (deprecated) way

        // Step 5: reading annotations while the program runs
        // OrderService.class = information about the class itself (not an object)
        // isAnnotationPresent(...) = does this class carry the @Service label?
        System.out.println("OrderService has @Service: "
                + OrderService.class.isAnnotationPresent(Service.class));   // true
        System.out.println("Square has @Service: "
                + Square.class.isAnnotationPresent(Service.class));         // false
    }
}
