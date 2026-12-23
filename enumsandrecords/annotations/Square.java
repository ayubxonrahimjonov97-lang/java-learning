package enumsandrecords.annotations;

public class Square extends Shape{
    private double side;

    public Square(double side){
        this.side = side;
    }

    @Override 
    public double getArea(){
        return side * side;
    }
    

    @Deprecated 
    public double area(){
        return getArea();
    }
}
