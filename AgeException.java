//user defined exception
class AgeException extends Exception {

    AgeException(String message) {
        super(message);
    }

    public static void main(String[] args) {

        int age = 15;

        try 
		{
            if (age < 18) 
			{
                throw new AgeException("Not eligible to vote");
            }
            System.out.println("Eligible to vote");
        } 
		catch (AgeException e) 
		{
            System.out.println("User Defined Exception Caught!");
            System.out.println(e.getMessage());
        }
    }
}