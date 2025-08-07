package loops.Patten;

import java.util.Scanner;
//A B C D
//A B C D
//A B C D
//A B C D

public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter a number of Rows : ");
        n = sc.nextInt();
        for(int i = 1;i<=n;i++){
            for(int j =1 ;j<=n;j++ ){
                System.out.print((char)(j+64) + " ");
            }
            System.out.println();
        }
    }
}
