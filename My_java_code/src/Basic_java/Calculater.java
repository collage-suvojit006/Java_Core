package Basic_java;
import  Array.*;

import java.util.Scanner;

public class Calculater {
    public static void main(String[] args) {
        double num1 ,num2,result=0;
        char operator;
        boolean falg = true;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Frist  Number :");
        num1 = sc.nextDouble();

        System.out.print("Enter Operator :(+,-,/,*,^) :");
        operator = sc.next().charAt(0);

        System.out.print("Enter Secend Number : ");
        num2 = sc.nextDouble();

        switch (operator){
            case '+' -> result= num1+ num2;
            case '-' -> result = num1 - num2;
            case '/' ->{
                if(num2==0){
                    System.out.println("Not divisable by 0");
                    falg = false;
                }
                result = num1/num2;
            }
            case '^' -> result = Math.pow(num1,num2);
            default -> {
                System.out.println("Not valid Operator");
                falg = false;
            }
        }
       if(falg){
           System.out.println("Result :" + result);
       }
    }
}
