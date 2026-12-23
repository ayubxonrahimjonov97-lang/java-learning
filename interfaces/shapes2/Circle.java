package interfaces.shapes2;

public class Circle extends Shapes {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    public double getRadius(){
        return radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override 
    public String toString(){
        return super.toString() + String.format(" circle r=%.2f, area=%.2f", radius, getArea());
    }
}
