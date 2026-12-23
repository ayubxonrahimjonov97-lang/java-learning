package controlflow;
import java.util.Arrays;
public class matrix{
    public static void main(String[] args){
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int sum1 = 0;
        int sum2 = 0;
        int sum3 = 0;
        int[] diag = new int[3];
        System.out.println("Matrix:");
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[i].length; j++){
                System.out.print(matrix[i][j] + " ");
                if(i == j){
                    diag[i] = matrix[i][j];
                }
                if(i == 0){
                    sum1 += matrix[i][j];
                }
                else if(i == 1){
                    sum2 += matrix[i][j];
                }
                else if(i == 2){
                    sum3 += matrix[i][j];
                }
            }
            System.out.println();
        }
        System.out.println("Sum of row 1: " + sum1);
        System.out.println("Sum of row 2: " + sum2);
        System.out.println("Sum of row 3: " + sum3);
        System.out.println("Diagonals: " + Arrays.toString(diag));

    }
}