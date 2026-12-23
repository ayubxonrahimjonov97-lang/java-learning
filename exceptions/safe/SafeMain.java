package exceptions.safe;

public class SafeMain {
    public static void main(String[] args){
        String[] inputs = {"42", "abc", "7", "3.5", "100"};
        for(String text : inputs){
            try{
                int n = Integer.parseInt(text) * 2;
                System.out.println(text + " doubled is " + n);
            }
            catch(NumberFormatException e){
                System.out.println(text + " is not a whole number");
            }
        }
        System.out.println("Done");
    }
}
