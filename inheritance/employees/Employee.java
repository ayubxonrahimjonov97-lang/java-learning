package inheritance.employees;

public class Employee {
    private String name;
    private double baseSalary;

    public Employee(String name, double baseSalary){
        this.name = name;
        if(baseSalary < 0){
            System.out.println("Base salary must be positive");
            this.baseSalary = 0;
        }
        else{
            this.baseSalary = baseSalary;
        }

    }

    public String getName(){
        return name;
    }
    
    public double getSalary(){
        return baseSalary;
    }


    @Override 
    public String toString(){
        return String.format("%s: $%.2f", name, getSalary());
    }

}
