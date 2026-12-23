package encapsulation.temperature;

public class tempMain {
    public static void main(String[] args){
        Temperature a = new Temperature(25);

        Temperature b = new Temperature (0);
       

        Temperature c = new Temperature(-500);

        Temperature k = new Temperature(-273.15);
        
        Temperature w = a.warmer(4);

        Temperature s = a.warmer(-1000);

        //a.celsius = 100;

        System.out.println(w);
        System.out.println(a);
        System.out.println(s);
        System.out.println(k);
        System.out.println(b);
        System.out.println(c);
    }
}
