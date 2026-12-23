package objects;
import java.util.Scanner;
public class passwordschecker{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Password: ");
        String password = input.nextLine();



        String specials = "!@#$%^&*";
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;
        int strength = 0;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c) && !hasUpper) {
                hasUpper = true;
                strength++;
            } else if (Character.isLowerCase(c) && !hasLower) {
                hasLower = true;
                strength++;
            } else if (Character.isDigit(c) && !hasDigit) {
                hasDigit = true;
                strength++;
            } else if (specials.indexOf(c) != -1 && !hasSpecial) {
                hasSpecial = true;
                strength++;
            }
        }
        boolean longEnough = password.length() >= 8; if (longEnough) strength++;
        input.close();
        


        System.out.println((longEnough ? "✅" : "❌") + " At least 8 characters");
        System.out.println((hasUpper ? "✅" : "❌") + " Contains an uppercase letter");
        System.out.println((hasLower ? "✅" : "❌") + " Contains a lowercase letter");
        System.out.println((hasDigit ? "✅" : "❌") + " Contains a digit");
        System.out.println((hasSpecial ? "✅" : "❌") + " Contains a special character (!@#$%^&*)");
        System.out.println("Strength: " + strength + "/5 - " + ((strength  == 5) ? "Strong" : strength >=3 ? "Medium" : "Weak"));


    }

    
}