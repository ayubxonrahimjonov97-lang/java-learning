package exceptions.age;

import java.util.Scanner;

public class AgeMain {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int age;
        while(true){
            System.out.print("Enter your age: ");
            String line = input.nextLine();
            try{
                age = Integer.parseInt(line.trim());
                if(age < 0){
                    System.out.println("Age cannot be negative");
                    continue;
                }
                break;
            }
            catch(NumberFormatException e){
                System.out.println("Enter a whole number!");
            }
        }
        System.out.println("You will be " + (age + 1) + " next year");

    }
}
