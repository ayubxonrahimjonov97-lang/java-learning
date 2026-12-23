package lists.grades;

public class Main {
    public static void main(String[] args){

        Student java = new Student("Huan");


        for(int i = 0; i < 12; i++){
            java.addGrades(i);
        }
        System.out.println(java.getAverage());
        System.out.println(java.getHighest());
        System.out.println(java.getLowest());
        java.getGrades().clear();
        System.out.println(java.getAverage());
        java.removeGrade(90);
        java.addGrades(99);
        java.removeGrade(99);

        Student em = new Student("s");
        System.out.println(em.getAverage());
        System.out.println(em.getHighest());
        System.out.println(em.getLowest());





    }
    
}
