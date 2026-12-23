package exceptions.expenses;


public record Expense(String name, double amount){
    public Expense{
        if(amount <= 0){
            throw new IllegalArgumentException("Amount must be positive");
        }
    }
    
}
