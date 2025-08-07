package loops;

import java.util.Scanner;

public class factorial_ofN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int n;
        System.out.print("Enter a number  : ");
        n = sc.nextInt();
        long fatc = 1;
        for(int i =1 ;i<=n;i++){
            fatc *=i;
            System.out.println(i +" Factorial : " + fatc);
        }
    }
}
