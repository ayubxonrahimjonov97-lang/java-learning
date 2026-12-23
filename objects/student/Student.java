package objects.student;

public class Student {
    String name;
    int grade;

    Student(String name, int grade) {
    this.name = name;
    this.grade = grade;
}

    boolean isPassing(){
        return grade >= 70;
    }

    @Override 
    public String toString(){
        return ("Name: " + name + ", Grade: " + grade);
    }
}
