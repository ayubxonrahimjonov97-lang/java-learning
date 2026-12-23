package generics.methods;
import java.util.List;

public class ListTools {
    public static<T> T last(List<T> list){
        if(list.isEmpty()) {throw new IllegalArgumentException("List is empty!");}
        return list.get(list.size() - 1);
    }

    public static<T> int count(List<T> list, T wanted){
        int count = 0;
        for(T item : list){
            if(item.equals(wanted)){
                count++;
            }
        }
        return count;
    }
}
