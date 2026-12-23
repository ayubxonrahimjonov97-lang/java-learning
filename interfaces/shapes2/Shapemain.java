package interfaces.shapes2;

public class Shapemain {
    public static void main(String[] args){
        Shapes[] shapes = new Shapes[]{
            new Rectangle("red", 5, 10),
            new Rectangle("blue", 4, 90),
            new Circle("green", 5),
            new Circle("black", 4587),
            new Triangle("yellow", 5, 10, 16),
            new Triangle("purple", 5, 10, 13)
        };
        double totalArea = 0;
        double largestArea = 0;

        for(Shapes shape : shapes){
            System.out.println(shape);
            totalArea += shape.getArea();
            if(shape.getArea() > largestArea){
                largestArea = shape.getArea();
            }
            if (shape instanceof Circle c) {
                System.out.printf("   radius = %.2f%n", c.getRadius());
            }
        }


        //Shapes k = new Shapes("red");
        System.out.printf("Total Area: %.2f%n", totalArea);
        System.out.printf("Largest Area: %.2f%n", largestArea);
    }
}
