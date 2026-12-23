package controlflow;
import java.util.Scanner;

public class multiplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Number: ");
        int n = input.nextInt();
        input.close();
        for(int i = 1; i <= 10; i++){
            System.out.printf("%d x %d = %d\n",n, i, n * i);
        }
        
    }

   
}