package loops;

import java.util.Scanner;

public class tablePrint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int number = sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.printf("%d X %d = %d  \n" ,number,i,i*number);
        }
    }
}
