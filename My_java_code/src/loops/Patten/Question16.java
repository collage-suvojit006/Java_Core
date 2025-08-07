package loops.Patten;

import java.util.Scanner;

public class Question16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n ;
        System.out.print("Enter a number : ");
        n = sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){

                System.out.print("  ");
            }
            for(int k=1;k<=(2*i-1);k++){
//                System.out.print("* ");
                System.out.print(i+" ");
//                System.out.print((char)(k+64)+" ");
            }
            System.out.println();
        }

        // Mathod 2
//    int nsp = n-1;
//            int nst=1;
////     int nst =n;
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=nsp;j++){
//                System.out.print("  ");
//            }
//            for(int k=1;k<=nst;k++){
//                System.out.print("* ");
//            }
//            nsp--;
//            nst+=2;
//            System.out.println();
//        }
    }
//


}
