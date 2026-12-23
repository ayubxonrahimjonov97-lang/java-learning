package exceptions.expenses;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

public class ExpensesMain {
    public static void main(String[] args){
        Path file = Path.of("expenses.txt");

        double total = 0;
        int skipped = 0;
        List<Expense> expenses = new ArrayList<>();

        try{
            Files.write(file, List.of("Coffee,4.50", "Bus,1.20", "Lunch,abc", "Gift,-5", "Book,12.00", "broken line"));
            List<String> lines = Files.readAllLines(file);
            

            for(String line : lines){
                try{
                    String[] parts = line.split(",");

                    if(parts.length != 2){
                        throw new BadLineException("expected name,amount");
                    }
                    String name = parts[0];
                    double amount = Double.parseDouble(parts[1]);

                    expenses.add(new Expense(name, amount));
                    total += amount;
                    System.out.printf("OK: %s %.2f%n", name, amount);
                }
                catch(BadLineException e){
                    System.out.println("Skipped \"" + line + "\": " + e.getMessage());
                    skipped++;
                }
                catch(NumberFormatException e){
                    System.out.println("Skipped \"" + line + "\": bad amount");
                    skipped++;
                }
                catch(IllegalArgumentException e){
                     System.out.println("Skipped \"" + line + "\": " + e.getMessage());
                     skipped++;
                }
            }
        }
        catch(IOException e){
            System.out.println("File problem: " + e.getMessage());
        }

        System.out.printf("Total: %.2f (%d expenses, %d skipped)%n", total, expenses.size(), skipped);



    }
}
