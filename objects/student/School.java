package objects.student;
import java.util.Scanner;


public class School {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Number of students: ");
        int number = input.nextInt();
        if(number <= 0){
            System.out.println("Invalid number!");
            input.close();
            return;
        }
        Student[] students = new Student[number];
        int highest = Integer.MIN_VALUE;
        Student best = null;
        double grades = 0;

        for(int i = 0; i < number; i++){
            System.out.print("Name: ");
            input.nextLine();
            String name  = input.nextLine();
            System.out.print("Grade: ");
            int grade = input.nextInt();
            grades += grade;
            students[i] = new Student(name, grade);
            if(grade > highest){
                highest = grade;
                best = students[i];
            }
        }

        for(Student c : students){
            System.out.println(c);
        }

        System.out.println("---------------------------------");
        System.out.println(best);
        System.out.println("---------------------------------");
        System.out.println("Passing students:");
        for(Student c : students){
            if(c.isPassing()){
                System.out.println("   " + c);
            }
        }
        System.out.printf("Average grade: %.2f%n", grades / number);
        input.close();
    
    }
}
