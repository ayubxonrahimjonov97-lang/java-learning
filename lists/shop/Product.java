package lists.shop;

import java.util.Objects;

record Product(String name, double price, Category category) {
    Product{
        Objects.requireNonNull(name, "name must not be null");
        Objects.requireNonNull(category, "category must not be null");
        if(price < 0){
            throw new IllegalArgumentException("price must be positive: " + price);
        }
        name = name.strip();

    }

    
}
