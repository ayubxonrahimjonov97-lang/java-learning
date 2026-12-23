package inheritance.vehicles;

public final class ElectricCar extends Car{
    private double batteryKWh;
    public ElectricCar(String brand, int doors, double batteryKWh){
        super(brand, doors);
        System.out.println("ElectricCar constructor");
        
        if(batteryKWh < 0){
            System.out.println("Battery capacity must be positive");
            this.batteryKWh = 0;
        }
        else{
            this.batteryKWh = batteryKWh;
        }
    }

    @Override 
    public String describe(){
        return super.describe() + ", Battery: " + batteryKWh + " kWh";
    }
}