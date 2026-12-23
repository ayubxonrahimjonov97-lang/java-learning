package inheritance.employees;

public class Manager extends Employee {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus){
        super(name, baseSalary);
        if(bonus < 0){
            System.out.println("Bonus must be positive");
            this.bonus = 0;
        }
        else{
            this.bonus = bonus;
        }
    }

    @Override 
    public double getSalary(){
        return super.getSalary() + bonus;
    }

}
