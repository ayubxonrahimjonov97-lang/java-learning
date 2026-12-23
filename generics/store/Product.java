package generics.store;

public record Product(int id, String name, double price) implements HasId {
    
}
