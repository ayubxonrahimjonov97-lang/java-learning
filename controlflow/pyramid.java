package controlflow;
import java.util.Scanner;
public class pyramid{
    public static void main(String[] args){
        String str ="*";
        Scanner input = new Scanner(System.in);
        System.out.print("Number: ");
        int n = input.nextInt();
        for(int i  = 1; i <= n; i++){
            for(int j = 1; j <= n - i; j++){
                System.out.print(" ");
            }
            System.out.print(str + "\n");
            str += "**";
        }
        input.close();
    }
}