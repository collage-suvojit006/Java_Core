package Function;

import java.util.Scanner;

public class parameterFunction {
   public static void fun(String x){
       System.out.println("Hello " + x);
   }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String name = sc.nextLine();
        fun(name);

    }
}
