package generics.store;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Store<T extends HasId> {
    private final Map<Integer, T> items = new LinkedHashMap<>();

    public void save(T item){
        if(item == null){
            throw new IllegalArgumentException("Cannot be NULL");
        }
        items.put(item.id(), item);
    }

    public T findById(int id){
        if(!items.containsKey(id)){
            throw new NotFoundException("No item with " + id);
        }

        return items.get(id);
    }


    public List<T> findAll(){
        return new ArrayList<>(items.values());
    }

    public int count(){
        if(items.isEmpty()){
            return 0;
        }
        return items.size();
    }

}
