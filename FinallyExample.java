public class FinallyExample {
    public static void main(String args[])
    {
        try{
            int x = 10/0;
            System.out.println(x);
        }
        catch(Exception e)
        {
            System.out.println("Error Occured do not divide by Zero");
        }
        finally{
            System.out.println("Finally block always execute");
        }
    }
}
