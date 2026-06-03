//exception class
public class Main4 {
    public static void main(String[] args) {

        try {
            int a = 10/0; 

        } catch (Exception e) {
            System.out.println("Exception Caught!");
            System.out.println(e);
        }

        System.out.println("Program continues");
    }
}