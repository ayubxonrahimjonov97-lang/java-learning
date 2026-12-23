package interfaces.shapes2;

public abstract class Shapes{
    private String color;

    public Shapes(String color){
        this.color = color;
    }
    public String getColor(){
        return color;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    @Override
    public String toString(){
        return String.format("%s shape", color);
    }
}