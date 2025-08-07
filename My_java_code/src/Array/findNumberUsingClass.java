package Array;

import java.util.Scanner;
import java.util.Arrays;
public class findNumberUsingClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enetr The size of the array  : ");
        int size = sc.nextInt();
        int [] arr = new int[size];

        for (int i = 0; i <size ; i++) {
            System.out.print("Enetr element at index  " + (i+1) + " : ");
            arr[i] = sc.nextInt();

        }
        System.out.print("The Array Elements :- ");
        for(int num : arr){
            System.out.print(num+" ");
        }
        System.out.println();
        Arrays.sort(arr);
        System.out.print("Sorted Array : ");
        for(int num : arr){
            System.out.print(" " + num);
        }

        System.out.print("\nEnter the number which whant to find : ");
        int findnum = sc.nextInt();
         int result = Arrays.binarySearch(arr,findnum);
        System.out.println(findnum + " is find at index " + (result+1));
    }
}
