package lists.todo;
import java.util.ArrayList;

public class TodoMain {
    public static void main(String[] args){
        ArrayList<String> tasks = new ArrayList<>();

        tasks.add("guan");
        tasks.add("suh");
        tasks.add("tehran");
        tasks.add("2er");

        System.out.println(tasks.size());

        tasks.add(0, "urgent");
        tasks.set(1, "✓ " + tasks.get(1));
        tasks.remove(2);
        tasks.remove("2er");
        System.out.println(tasks);
        int pos = tasks.indexOf("tehran");
        if (pos == -1) System.out.println("not found");
        else System.out.println("tehran is at position " + pos);

        System.out.println(tasks.remove("Nonexistent"));


    }
}
