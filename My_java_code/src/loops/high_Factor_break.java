package loops;

import java.util.Scanner;

public class high_Factor_break {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter a Number : ");
        n = sc.nextInt();
        int fac=1;
        for(int i=n-1;i>=1;i--){   // backside iteration is minimul
            if(n%i==0) {
                fac=i;
                break;
            }
        }
        System.out.println(n+" Highat Factor is : "+ fac);
    }
}
