package loops.Patten;

import java.util.Scanner;


public class Question14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n ;
        System.out.print("Enter a number : ");
        n = sc.nextInt();
//        for(int i = 1;i<=n;i++){
//            for(int j=1;j<=n;j++){
//                if((i+j)<=n) System.out.print("  ");
//                else System.out.print("* ");
//            }
//            System.out.println();
//        }
    // Mathod -2
     for(int i = 1 ;i<=n;i++){
         for(int j = 1; j<=n-i;j++){
             System.out.print(" ");

         }

         for(int k = 1;k<=i;k++){
             System.out.print("* " );
         }
         System.out.println();
     }

//        int j;
//        for(int i=1;i<=n;i++){
//            for( j=1;j<=n-i;j++){
//                System.out.print("  ");
//            }
//            for(int k=1;k<=i;k++){
////                System.out.print("* ");
////                System.out.print(k+" ");
////                System.out.print(i+" ");
//                System.out.print((char)(j+64)+  " ");
//            }
//            System.out.println();
//
//        }

    }


}
