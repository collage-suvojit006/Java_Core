package ExceptionsHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Check_Throw_Exception {
    public static void main(String[] args)  throws  Exception{

        mathod();

    }

    public  static  void mathod() throws  Exception{
        try{
            FileReader  obj = new FileReader("test.txt");
        } catch (Exception e){
            System.out.println("Check Exception ");
            throw  new FileNotFoundException("file not found");
        }
    }
}
