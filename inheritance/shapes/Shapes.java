package inheritance.shapes;

public class Shapes{
    private String color;

    public Shapes(String color){
        this.color = color;
    }
    String getColor(){
        return color;
    }

    double getArea(){
        return 0;
    }

    double getPerimeter(){
        return 0;
    }

    @Override
    public String toString(){
        return String.format("%s shape", color);
    }
}