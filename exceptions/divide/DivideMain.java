package exceptions.divide;

public class DivideMain {
    public static void main(String[] args){
        String[] inputs = {"10", "0", "abc", "4"};
        for(String text : inputs){
            try{
                int num = Integer.parseInt(text);
                int result = 100 / num;
                System.out.println("100 / " + num + " = " + result);
            }
            catch(NumberFormatException e){
                System.out.println(text + " is not a number");
            }
            catch(ArithmeticException e){
                System.out.println("Can't divide 100 by 0");
            }
        }
        System.out.println("Done");
    }
}
