package loops;

import java.util.Scanner;

public class reverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number;
        System.out.print("Enetr a number : ");
        number = sc.nextInt();
        int temp = number;
        int reverde=0,lastdigit;
        while(temp!=0){
            lastdigit = temp%10;
            reverde = reverde*10+lastdigit;
            temp = temp/10;
        }
        System.out.println("The Reverse Number  is : " + reverde);
        System.out.println("Sum of the severse and real number : " + (reverde+number));
    }
}
