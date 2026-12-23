package inheritance.employees;

public class Intern extends Employee {
    
    public Intern(String name, double baseSalary){
        super(name, baseSalary);
    }

    @Override 
    public double getSalary(){
        return super.getSalary() * 0.5;
    }
}
