package loops.Patten;

import java.util.Scanner;

public class Question20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n ;
        System.out.print("Enter a number : ");
        n = sc.nextInt();

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("* ");
            }


            System.out.println();
        }
//
//        for(int m=n-1;m>=1;m--){
//            for(int o=1;o<=n-m;o++){
//                System.out.print("  ");
//            }
//            for(int p=1;p<=2*m-1;p++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }

        for(int i=n;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int k=1;k<=2*i-1;k++){
                System.out.print("* ");
            }


            System.out.println();
        }


    }
}

