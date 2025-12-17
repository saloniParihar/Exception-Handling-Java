
 class CustomException extends Exception{
    public CustomException(String message)
    {
        super(message);
    }
}
public class CustomExceptionTest {
static public void checkMarks(int mark)throws CustomException
{
    {
        if(mark<40)
        {
            throw new CustomException("Student Failed");
        }
        else{
            System.out.println("Student Passed");
        }
    }
}

    public static void main(String args[]) {

        try {
            checkMarks(50);
        } catch(CustomException e) {
            System.out.println(e.getMessage());
        }
    }
}
