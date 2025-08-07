package loops;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        int n,sum=1,lastdig;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number :");
        n = sc.nextInt();
        while(n!=0){
            lastdig = n%10;
            if(lastdig!=0) sum*=lastdig;
            n=n/10;
        }
        System.out.println("Product of the digits is : " + sum);
    }
}
