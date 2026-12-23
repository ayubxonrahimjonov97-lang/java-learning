package controlflow;
import java.util.Scanner;
import java.util.Arrays;
 public class grades{
     public static void main(String[] args){
         Scanner input = new Scanner(System.in);
        System.out.print("How many students? ");
        int n = input.nextInt();
        if (n <= 0) {
            System.out.println("No students.");
            input.close();
            return;
        }
        int[] grades = new int[n];
        for(int i = 0; i < n; i++){
            System.out.print("Grade for student " + (i + 1) + ": ");
            grades[i] = input.nextInt();
        }
        System.out.println("Scores: " + Arrays.toString(grades));
        System.out.printf("Average: %.2f%n", average(grades));
        System.out.printf("Highest: %d%n", max(grades));
        System.out.printf("Lowest: %d%n", min(grades));
        System.out.printf("Above average: %d%n", countAbove(grades));
        System.out.printf("Passed (>=70): %d/%d%n", passed(grades), n);

        input.close();
     }
 
     static int sum(int[] arr){
        int n = arr.length;
        int sum = 0;
        for(int i = 0; i < n; i++){
            sum += arr[i];
        }
        return sum;
    }

    static double average(int[] arr){
        return (double) sum(arr) / arr.length;
    }

    static int max(int[] arr){
    int n = arr.length;
    int max = arr[0];
    for(int i = 1; i < n; i++){
        if(arr[i] > max){
            max = arr[i];
        }
    }
    return max;
    }

    static int min(int[] arr){
        int n = arr.length;
        int min = arr[0];
        for(int i = 1; i < n; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }

    static int countAbove(int[] arr){
        int count = 0;
        int n = arr.length;
        double avg = average(arr);
        for(int i = 0; i < n; i++){
            if(arr[i] > avg){
                count++;
            }
        }
        return count;
    }

    static int passed(int[] arr){
        int count = 0;
        int n = arr.length;
        for(int i = 0; i < n; i++){
            if(arr[i] >= 70){
                count++;
            }
        }
        return count;
    }
 }









