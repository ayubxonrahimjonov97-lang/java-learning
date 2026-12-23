package controlflow;


public class mathtools{
    public static void main(String[] args){
       System.out.println( max(3, 9));
        System.out.println(isEven(4));
        System.out.println(sumTo(89));
        System.out.println(factorial(9));
        System.out.println(isPrime(49));

    }

    static int max(int a, int b){
        if(a > b){
            return a;
        }
        else{
            return b;
        }
    }

    static boolean isEven(int n){
        return n % 2 == 0;
    }
    static int sumTo(int a){
        int ans = 0;
        for(int i = 1; i <= a; i++){
            ans += i;
        }
        return ans;
    }

    static long factorial(int n){
        long ans = 1L;
        for(int i = 1; i <= n; i++){
            ans *= i;
        }
        return ans;
    }


    static boolean isPrime(int n){
        
        if(n < 2){
            return false;
        }

        for(int i = 2; i * i <= n; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
}