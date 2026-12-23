package inheritance.vehicles;

public class Vehicle {
    private String brand;
    public Vehicle(String brand){
        this.brand  = brand;
        System.out.println("Vehicle constructor");
    }

    public String describe(){
        return "Brand: " + brand;
    }

}
