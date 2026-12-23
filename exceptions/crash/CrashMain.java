package exceptions.crash;

public class CrashMain {
    static void a(){
        b();
    }
    static void b(){
        c();
    }
    static void c(){
        int x = 10 / 0;
    }

    public static void main(String[] args){
        System.out.println("Start");
        a();
        System.out.println("end");
    }
}
