package generics.repository;
import java.util.List;
public interface Repository<T, ID> {
    void save(T item);
    T findByID(ID id);
    List<T> findAll();
}
