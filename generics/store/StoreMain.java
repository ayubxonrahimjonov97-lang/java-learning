package generics.store;

public class StoreMain {
    public static void main(String[] args){
        Store<Product> pro = new Store<>();

        pro.save(new Product(23, "ruka", 78));
        pro.save(new Product(3, "dsa", 8));
        pro.save(new Product(2, "java", 23));

        System.out.println(pro.findAll());


        Store<Customer> customers = new Store<>();

        customers.save(new Customer(4, "claude"));
        customers.save(new Customer(90, "chat"));

        System.out.println(customers.findAll());
        System.out.println(customers.findById(99));
    }
}
