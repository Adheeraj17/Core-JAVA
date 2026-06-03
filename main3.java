//multiple catch blocks
class Main3 {
    public static void main(String[] args) {
        try {
            int[] arr = {10,0,30};
            System.out.println(arr[0]/arr[1]);     
            System.out.println(arr[5]); 
        } 
		catch (ArithmeticException e) 
		{
            System.out.println("Arithmetic Exception Caught!");
        } 
		catch (ArrayIndexOutOfBoundsException e) 
		{
            System.out.println("Array Index Out Of Bounds Exception Caught!");
        } 
		catch (Exception e)
		{
            System.out.println("Some Other Exception Caught!");
        }
        System.out.println("Program continues...");
    }
}