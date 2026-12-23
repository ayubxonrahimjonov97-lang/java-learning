package lists.cleanup;
import java.util.ArrayList;
//import java.util.Iterator;
import java.util.List;

public class CleanupMain {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<Integer>();
        nums.add(4);
        nums.add(7);
        nums.add(7);
        nums.add(2);
        nums.add(7);
        nums.add(9);
        // for(int i = 0; i < nums.size(); i++){
        //     if(nums.get(i) == 7){
        //         nums.remove(i);  //elements get 1 point to left, so it skips i+1 and the next point will be i+2
        //     }
        // }
        // System.out.println(nums);
        // for(int i = nums.size() - 1; i >= 0; i--){
        //     if(nums.get(i) == 7){
        //         nums.remove(i);
        //     }
        // }
        // System.out.println(nums);

        // Iterator<Integer> it = nums.iterator();
        // while(it.hasNext()){
        //     int num = it.next();
        //     if(num == 7){
        //         it.remove();
        //     }
        // }
        // System.out.println(nums);

        // nums.removeIf(num -> num == 7);
        // System.out.println(nums);

        ArrayList<String> tasks = new ArrayList<>(List.of("✓ wash car", "buy milk", "✓ pay bills", "call mom"));
        tasks.removeIf(task -> task.startsWith("✓"));

        for(int i = 0; i < tasks.size(); i++){
            String upper = tasks.get(i).toUpperCase();
            tasks.set(i, upper);
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }



    }    
}
