package interfaces.payments;

public class PayableMain {
    public static void main(String[] args){
        Payable[] payables = new Payable[]{
            new Invoice("Part1", 2, 3),
            new Invoice("Part2", 4, 90),
            new Employee("g'isht", 15000),
            new Employee("Sudoku", -4500)
        };
        double totalPay = 0;

        for(Payable payable : payables){
            System.out.println(payable + " -> " + payable.describe());
            totalPay += payable.getPaymentAmount();
        }
        System.out.printf("Total Payment: $%.2f%n", totalPay);

    }
    
}
