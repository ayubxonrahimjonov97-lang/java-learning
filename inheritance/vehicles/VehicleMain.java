package inheritance.vehicles;

public class VehicleMain {
    public static void main(String[] args) {
        ElectricCar e = new ElectricCar("Tesla", 4, 75);
        System.out.println(e.describe());
    }
}
