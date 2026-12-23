package encapsulation.student;
import java.util.Arrays;

public class StudentMain {
    public static void main(String[] args){
        Student rudo = new Student("Rudo");

        rudo.addGrade(99);
        rudo.addGrade(0);
        rudo.addGrade(123);

        System.out.println(rudo.getAverage());

        rudo.getGrades()[0] = 83;
        System.out.println(rudo.getAverage());


        System.out.println(rudo.getHighest());
        System.out.println(Arrays.toString(rudo.getGrades()));



    }
}
