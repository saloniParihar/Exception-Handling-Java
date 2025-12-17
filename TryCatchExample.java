public class TryCatchExample {
    public static void main(String args[])
    {
        try{
            int a = 10/0;
        }
        catch(ArithmeticException e)
        {
            System.out.println("Error cannot divide by zero");
        }
        System.out.println("Program Continues"); 
    }
    
}
