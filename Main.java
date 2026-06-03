//Exception handling
public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
		try
		{
            System.out.println(a/b);

        } catch (ArithmeticException e) 
		{
            System.out.println("Arithmetic Exception Caught!");
            System.out.println(e);
        }
		System.out.println(a+b);
		System.out.println(a-b);
    }
}