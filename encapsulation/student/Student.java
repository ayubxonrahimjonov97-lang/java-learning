package encapsulation.student;
import java.util.Arrays;

public class Student{
    private String name;
    private int[] grades;
    private int count = 0;


    public Student(String name){
        this.name = name;
        grades = new int[10];

    }
    public String getName(){
        return name;
    }

    public void addGrade(int g){
        if(count >= grades.length){
            System.out.println("No room to put grades!");
            return;
        }
        else if(g < 0){
            System.out.println("Grade must be positive");
            return;
        }
        else if(g > 100){
            System.out.println("Grade cannot be higher than 100");
            return;
        }
        else{
            grades[count] = g;
            count++;
        }
    }


    public double getAverage(){

        if(count  == 0){
            return 0;
        }
        double sum = 0;
        for(int c = 0; c < count; c++){ sum += grades[c];}
        return sum / count;
        
    }


    public int getHighest(){
        if(count  == 0){
            return 0;
        }
        int high = grades[0];
        for(int c = 0; c < count; c++){
        if(grades[c] > high){
            high = grades[c];
        }
        }

        return high;
    }


    public int[] getGrades(){
        return Arrays.copyOf(grades, count);
    }
}