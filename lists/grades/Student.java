package lists.grades;
import java.util.ArrayList;


public class Student {
    private final String name;
    private final ArrayList<Integer> grades = new ArrayList<>();

    public Student(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public void addGrades(int n){
        if(n < 0 || n > 100){
            System.out.println("Grades must be between 0 and 100");
            return;
        }
        this.grades.add(n);
    }

    public double getAverage(){
        if(grades.size() == 0){
            return 0;
        }
        double sum = 0;
        for(int i = 0; i < grades.size(); i++){
            sum += grades.get(i);
        }
        return (double)sum / grades.size();
    }
    public int getHighest(){
        int max = 0;
        for(int i = 0; i < grades.size(); i++){
            if(grades.get(i) > max){
                max = grades.get(i);
            }
        }
        return max;
    }
    public int getLowest(){
        if(grades.size() == 0){
            return 0;
        }
        int min = grades.get(0);
        for(int i = 1; i < grades.size(); i++){
            if(grades.get(i) < min){
                min = grades.get(i);
            }
        }
        return min;
    }

    public void removeGrade(int n){
        if(!grades.remove(Integer.valueOf(n))){
            System.out.println("Not found");
        }
    }
    public ArrayList<Integer> getGrades(){
        return new ArrayList<>(grades);
    }
}