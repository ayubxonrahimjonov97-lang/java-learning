package controlflow;
public class temperature{
    public static void main(String[] args){
        for(int i = 0; i <= 100; i+=10){
            System.out.println(i + "C = " + celsiusToFahrenheit(i) + "F");
        }
    }

    static double celsiusToFahrenheit(double c){
        return (c * 9.0 / 5) + 32;
    }
    static double fahrenheitToCelsius(double f){
        return (f - 32) * 5.0 / 9;
    }



}