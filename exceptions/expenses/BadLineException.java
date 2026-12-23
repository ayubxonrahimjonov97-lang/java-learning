package exceptions.expenses;

public class BadLineException extends RuntimeException{
    public BadLineException(String message){
        super(message);
    }
}
