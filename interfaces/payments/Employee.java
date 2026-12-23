package interfaces.payments;

public class Employee implements Payable {
    private String name;
    private double salary;

    public Employee(String name, double salary){
        if(salary < 0){
            System.out.println("Salary cannot be negative. Setting salary to 0.");
            this.salary = 0;
        }
        else{
            this.salary = salary;
        }
        this.name = name;
        
    }

    @Override 
    public double getPaymentAmount(){
        return salary;
    }

    @Override 
    public String toString(){
        return String.format("Employee: %s, Salary: $%.2f", name, salary);
    }

    public String getName() {
        return name;
    }
    public double getSalary() {
        return salary;
    }


}
