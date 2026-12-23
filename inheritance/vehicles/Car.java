package inheritance.vehicles;

public class Car extends Vehicle {
    private int doors;
    public Car(String brand, int doors) {
        super(brand);
        this.doors = doors;
        System.out.println("Car constructor");
        
    }


    @Override 
    public String describe(){
        return super.describe() + ", Doors: " + doors;
    }
}
