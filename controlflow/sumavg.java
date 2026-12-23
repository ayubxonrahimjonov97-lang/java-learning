package controlflow;
import java.util.Scanner;

public class sumavg{
    public static void main(String[] args){
        Scanner input  = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int n = input.nextInt();
        int sum = 0;
        int largest = Integer.MIN_VALUE;
        for(int i = 1; i <= n; i++){
            System.out.print("Number " + i + ": ");
            int num = input.nextInt();
            sum += num;
            if(num > largest){
                largest = num;
            }
        }
        if(n > 0){
            double avg = (double)sum / n;
            System.out.printf("Sum: %d%n", sum);
            System.out.printf("Average: %.2f%n", avg);
            System.out.printf("Largest: %d%n", largest);
        }
        input.close();
    }
}