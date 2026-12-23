package encapsulation.temperature;

public class Temperature {


    public final static double ABS_ZERO = -273.15;

    private final double celsius;

    public Temperature(double celsius){
        if(celsius < ABS_ZERO){
            System.out.println("Warning: below absolute zero, using " + ABS_ZERO);
            this.celsius = ABS_ZERO;
        }
        else{
            this.celsius = celsius;
        }
    }

    public double getCelsius(){
        return celsius;
    }

    public double getFahrenheit(){
        return celsius * 9.0 / 5 + 32;
    }
    public double getKelvin(){
        return celsius + 273.15;
    }


    public Temperature warmer(double celsius){
        return new Temperature(this.celsius + celsius);
    }



    @Override 
    public String toString(){
        return String.format("%.2f°C (%.2f°F)", celsius, getFahrenheit());
    }


}
