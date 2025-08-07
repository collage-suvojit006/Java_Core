package FileHandling;
import java.io.FileWriter;
import  java.io.IOException;
import java.io.File;
public class Basic {
    public static void main(String[] args) {
        File file = new File("Demo.txt");
        try{
           if(file.createNewFile()){
               System.out.println("File is created " + file.getName());
           }
           else{
               System.out.println("File is already exited ");
           }


        } catch (Exception e) {
            System.out.println("An error occurred !!");
            e.printStackTrace();
        }
    }
}
