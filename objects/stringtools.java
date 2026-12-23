package objects;

public class stringtools{
    public static void main(String[] args){
        System.out.println(Reverse("xyz"));
        System.out.println(isPalindrome("racecar"));
        System.out.println(countVowels("Programming"));
        System.out.println(capitalize("GuadaLajaRa"));
        System.out.println(countwords(". de mua.   se ku  wdcjb3 "));
        System.out.println(compress("aaaaaaaannnnnnffbcddd"));

    }

    static String Reverse(String s){
        StringBuilder sb = new StringBuilder();
        for(int i = s.length() - 1; i >= 0; i--){
            sb.append(s.charAt(i));
        }
        String x = sb.toString();
        return x;
    }
    static boolean isPalindrome(String s){
        s = s.toLowerCase();
        int n = s.length();
        for(int i = 0; i < n / 2; i++){
            if(s.charAt(i) != s.charAt(n - 1 - i)){
                return false;
            }
        }
        return true;
    }
    static int countVowels(String s){
        int n = s.length();
        int count  = 0;
        for(int i = 0; i < n; i++){
            char c = Character.toLowerCase(s.charAt(i));
            if(c == 'a' || c == 'o' || c == 'i' || c == 'u' || c == 'e'){
                count++;
            }
        }
        return count;
    }
    static String capitalize(String s){
        if(s.isEmpty()) return s;
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toUpperCase(s.charAt(0)));
        sb.append(s.substring(1).toLowerCase());
        return sb.toString();
    }

    static int countwords(String s){
        s = s.trim();
        int n = s.length();
        int count  = 1;
        if(n == 0){
            return 0;
        }
        for(int i = 0; i < n - 1; i++){
            if(s.charAt(i) != ' ' && s.charAt(i + 1) == ' '){
                count++;
            }
        }
        return count;
    }

    static String compress(String s) {
        if (s.isEmpty()) {
            return "";                 // edge case first
        }

        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {                 // same character as the previous one?
                count++;
            } else {
                sb.append(s.charAt(i - 1)).append(count);   // write the previous char and its count
                count = 1;
            }
        }

        sb.append(s.charAt(s.length() - 1)).append(count);    // write the LAST run
        return sb.toString();
    }
}