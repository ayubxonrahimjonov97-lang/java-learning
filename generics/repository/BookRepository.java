package generics.repository;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class BookRepository implements Repository<Book, Integer>{
    private final Map<Integer, Book> books = new LinkedHashMap<>();

    @Override
    public void save(Book book){
        if(book == null){
            throw new IllegalArgumentException("Book cannot be null");
        }
        books.put(book.id(), book);
    }


    @Override
    public Book findByID(Integer ID){
        if(ID == null || !books.containsKey(ID)){
            throw new BookNotFoundException("No book with id " + ID);
        }
        return books.get(ID);
    }

    

    @Override
    public List<Book> findAll(){
        return new ArrayList<>(books.values());
    }

    
}
