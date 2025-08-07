package ExceptionsHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CheckedException_throws  {
//    public static void main(String[] args) {
//        // FileReader fileReader = new FileReader("hello.txt");  Unhandled exception: java. io. FileNotFoundException
//        try{
//            FileReader fileReader = new FileReader("Hello.txt");
//        }catch (FileNotFoundException e){
//            System.out.println(e);
//        }
//    }

    public static void main(String[] args)  {

        try {
            method3();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        // System.out.println("Hendel the exception ");

    }

    public static void method3() throws Exception {
        method2();
    }

    public static void method2() throws IOException {
        method1();
    }

    public static void method1() throws FileNotFoundException {
        FileReader fileReader = new FileReader("Hello.txt");
    }


}
