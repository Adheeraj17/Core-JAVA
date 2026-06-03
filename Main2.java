public class Main2 {
    public static void main(String[] args) 
	{
        int[] arr = {10, 20, 30};
        try 
		{
            System.out.println(arr[5]); 

        } 
		catch (ArrayIndexOutOfBoundsException e) 
		{
            System.out.println("Array Index Out Of Bounds Exception Caught!");
            System.out.println(e);
        }
        System.out.println("Program continues");
    }
}