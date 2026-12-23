package interfaces.shapes2;

public class Triangle extends Shapes {
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(String color, double sideA, double sideB, double sideC){
        super(color);
        if(sideA <= 0 || sideB <= 0 || sideC <= 0 || (sideA + sideB <= sideC) || (sideA + sideC <= sideB) || (sideB + sideC <= sideA)){
            System.out.println("Invalid triangle sides");
            this.sideA = 0;
            this.sideB = 0;
            this.sideC = 0;
        } else {
            this.sideA = sideA;
            this.sideB = sideB;
            this.sideC = sideC;
        }
    }

    @Override 
    public double getArea(){
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override 
    public double getPerimeter(){
        return sideA + sideB + sideC;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" triangle a=%.2f, b=%.2f, c=%.2f, area=%.2f", sideA, sideB, sideC, getArea());
    }
}
