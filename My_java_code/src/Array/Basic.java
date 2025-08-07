package Array;

import java.util.Scanner;

public class Basic {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
       int num =sc.nextInt();
        int[] arr;
        arr  = new int[num];
//        System.out.println(arr[0]);

        for(int i=0; i<=4;i++)
        {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i <= 4; i++) {
            System.out.print(" "+arr[i]);
        }

        
    }
}
