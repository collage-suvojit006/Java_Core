package loops;

import java.util.Scanner;

//
public class prime {
    public static void main(String[] args) {
        double number;
        boolean flag=true;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        number = sc.nextDouble();
        for(int i=2;i<=Math.sqrt(number);i++){
            if(number%i==0){
                flag = false;
                break;

            }
        }
        if(number==1){
            System.out.println("1 is not prime or not prime ");
        }
        else if (flag){
            System.out.println(number+" is Prime");
        }
        else {
            System.out.println(number + " is composite ");
        }

    }
}
