package inheritance.shapes;

public class Shapemain {
    public static void main(String[] args){
        Shapes[] shapes = new Shapes[]{
            new Rectangle("red", 5, 10),
            new Rectangle("blue", 4, 90),
            new Circle("green", 5),
            new Circle("black", 4587)
        };
        double totalArea = 0;
        double largestArea = 0;

        for(Shapes shape : shapes){
            System.out.println(shape);
            totalArea += shape.getArea();
            if(shape.getArea() > largestArea){
                largestArea = shape.getArea();
            }
        }
        System.out.printf("Total Area: %.2f%n", totalArea);
        System.out.printf("Largest Area: %.2f%n", largestArea);
    }
}
