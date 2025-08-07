package loops.Patten;

import java.util.Scanner;
//        1
//        1 3
//        1 3 5
//        1 3 5 7
public class Question8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number : ");
        int n = sc.nextInt();
//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print((2*j-1)+" ");
//            }
//            System.out.println();
//        }

        //Mathdo-2
        for(int i=1;i<=n;i++){
            int value=1;
            for(int j=1;j<=i;j++){
                System.out.print(value + " ");
                value=value+2;
            }
            System.out.println();
        }
    }
}
