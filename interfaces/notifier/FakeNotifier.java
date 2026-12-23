package interfaces.notifier;

public class FakeNotifier implements Notifier {
    private int count = 0;

    @Override 
    public void send(String to, String message){
        count++;
    }

    public int getCount(){
        return count;
    }
    

}
