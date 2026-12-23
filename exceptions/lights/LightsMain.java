package exceptions.lights;

public class LightsMain {
    static void useRoom(String task) {
        System.out.println("Lights on");
        try {
            if (task.equals("bad")) {
                Integer.parseInt("x");       
            }
            if (task.equals("crash")) {
                int x = 10 / 0;               
            }
            System.out.println("Working: " + task);
        } catch (NumberFormatException e) {
            System.out.println("Caught a bad number");
        } finally {
            System.out.println("Lights off");   
        }
    }

    public static void main(String[] args){
        useRoom("read");
        useRoom("bad");
        useRoom("crash");
    }
}
