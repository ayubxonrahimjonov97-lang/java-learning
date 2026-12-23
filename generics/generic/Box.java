package generics.generic;

public class Box<T> {
    private final T value;

    public Box(T value){
        this.value = value;
    }
    public T get(){
        return value;
    }

    public boolean isEmpty(){
        return value == null;
    }
}
