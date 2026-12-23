package interfaces.notifier;

public class EmailNotifier implements Notifier {

    @Override 
    public void send(String to, String message){
        System.out.printf("[EMAIL to %s] %s%n", to, message);
    }
}
