package Array;

import java.util.Scanner;

public class _2Darray {
    public static void main(String[] args) {
//        int arr[][]= {
//                {1, 2, 3, 4, 5},
//                {1, 2, 3, 4, 5},
//                {1, 2, 3, 4, 5}
//        };
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row number : ");
        int row = sc.nextInt();
        System.out.print("Enter column : ");
        int column = sc.nextInt();
        int[][] arr = new int[row][column];
        for (int i = 0; i < arr.length; i++) {
             for(int j =0;j<arr[i].length;j++){
                 System.out.print("Enter element at index "+ "["+(i+1)+"]" +" [" +(j+1) +"] :");
                 arr[i][j] = sc.nextInt();
             }
            System.out.println();
        }
        System.out.println("2D Array Element :-");
        for(int [] temp : arr){
            for(int element : temp){
                System.out.print(" " + element);
            }
            System.out.println();
        }


    }
}
