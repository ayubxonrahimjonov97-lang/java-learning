package generics.repository;

public class RepositoryMain {
    public static void main(String[] args){
        Repository<Book, Integer> repo = new BookRepository();
        repo.save(new Book(1, "Java"));
        repo.save(new Book(3, "Quant"));
        repo.save(new Book(90, "Krik"));

        System.out.println(repo.findByID(3));
        System.out.println(repo.findAll());
        
        
        try {
            System.out.println(repo.findByID(99));
        } catch (BookNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

       
    }
}
