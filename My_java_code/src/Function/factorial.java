package Function;

import java.util.Scanner;

public class factorial {
    public static int factorial(int n){
       if(n<0) {
           System.out.println("Invalid number ");
           return 0;
       }
        long fac =1;
        for(int i=1;i<=n;i++){
            fac*=i;
        }
        System.out.println("The Factorial of " + n + " is :" + fac);
        return (int) fac;
    }
    public static int Ncr(int N, int r){
        if(N<r) {
            System.out.println("Invalide number ");
            return 0;
        }
        int ncr = factorial(N)/(factorial(r)*factorial(N-r));
        return ncr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Eneter a number : ");
        int n = sc.nextInt();
        factorial(n);
        int result = Ncr(5,2);
        System.out.println(result);
    }
}
