package interfaces.shapes2;

public class Rectangle extends Shapes{
   private double width;
   private double height;
   

   public Rectangle(String color, double width, double height){
        super(color);
        this.width = width;
        this.height = height;
   }

   @Override 
   public double getArea(){
        return width * height;
   }

   @Override 
   public double getPerimeter(){
        return 2 * (width + height);
   }

   @Override 
   public String toString(){
        return super.toString() + String.format(" rectangle w=%.2f, h=%.2f, area=%.2f", width, height, getArea());
   }


}

    

