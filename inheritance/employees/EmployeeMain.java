package inheritance.employees;

public class EmployeeMain {
    public static void main(String[] args) {
        double payroll = 0;
        Employee[] staff = {
            new Employee("Alice", 5000),
            new Manager("Bob", 7000, 2000),
            new Intern("Cara", 3000),
            new Manager("Dan", -100, 500)    // edge case
        };
        for(Employee e : staff){
            System.out.println(e);
            payroll += e.getSalary();
        }
        System.out.printf("Total payroll: $%.2f%n", payroll);
    }
}
