package generics.box;

public class ObjectBox {
    private final Object value;

    public ObjectBox(Object value){
        this.value = value;
    }

    public Object get(){
        return value;
    }
}
