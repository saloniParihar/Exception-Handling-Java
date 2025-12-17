import java.io.IOException;

import javax.imageio.IIOException;
public class ThrowsExample {
static void readfile() throws IOException
{
    throw new IOException("file not Found");
}
public static void main(String args[])
{
    try{
        readfile();
    }
    catch(IOException e)
    {
        System.out.println(e.getMessage());
    }
} 
}
