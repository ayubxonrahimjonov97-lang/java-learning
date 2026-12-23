package controlflow;
import java.util.Arrays;
public class arraytools{
    public static void main(String[] args){
        System.out.println(sum(new int[]{1, 2, 3, 4, 5}));
        System.out.println(average(new int[]{1, 2, 3, 4, 5}));
        System.out.println(max(new int[]{1, 2, 3, 4, 5}));
        System.out.println(indexof(new int[]{1, 2, 3, 4, 5}, 3));
        System.out.println(counteven(new int[]{1, 2, 3, 4, 5}));
        System.out.println(Arrays.toString(reverse(new int[]{1, 2, 3, 4, 5})));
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

    static int indexof(int[] arr, int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }

    static int counteven(int[] arr){
        int count = 0;
        int n = arr.length;
        for(int i = 0; i < n; i++){
            if(arr[i] % 2 == 0){
                count++;
            }
        }
        return count;
    }

    static int[] reverse(int[] arr){
        int n = arr.length;
        int[] reversed = new int[n];
        for(int i = 0; i < n; i++){
            reversed[i] = arr[n - 1 - i];
        }
        return reversed;
    }
}