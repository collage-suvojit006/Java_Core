package loops.Patten;

import java.util.Scanner;

//        * * * * * * * * *
//        *               *
//        *               *
//        * * * * * * * * *
public class Question12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m,n;
        System.out.print("Enter a number of Rows : ");
        m = sc.nextInt();
        System.out.print("Enter Number of columns  : ");
        n = sc.nextInt();

        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                if(i==1|| i==m || j==1 || j==n) System.out.print("* ");
                else System.out.print("  ");

            }
            System.out.println();
        }
    }
}
