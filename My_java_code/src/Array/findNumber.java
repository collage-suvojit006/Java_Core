package Array;

import java.util.Scanner;

public class findNumber {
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

        System.out.print("\nEnter the number which whant to find : ");
        int findnum = sc.nextInt();
         boolean isfind = false;
         int i;
        for ( i = 0; i < arr.length; i++) {
            if(arr[i] ==findnum){
                isfind = true ;
                break;
            }
            else{
                isfind = false;
            }

        }

        if(isfind){
            System.out.println("your find number is " + findnum + " at " + (i+1) + " index") ;
        }
        else {
            System.out.println("Your number is not find !!!");
        }


        sc.close();
    }
}
