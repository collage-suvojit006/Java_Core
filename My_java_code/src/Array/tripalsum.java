package Array;

import java.util.Scanner;

public class tripalsum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The size of the  Array : ");
        int num =sc.nextInt();
        int[] arr= new int[num];

        for(int i=0; i<arr.length;i++)
        {
            System.out.print("Enter a element at index "+ (i+1) + " :");
            arr[i] = sc.nextInt();
        }
        System.out.println("The original array :");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(" "+arr[i]);
        }

        System.out.print("\nEnter the three sum target element : ");
        int sum = sc.nextInt();
        int count=0;
        for(int i =0 ;i<arr.length;i++){
            for(int j =i+1;j<arr.length;j++){
                for(int k = j+1;k<arr.length;k++){
                    if((arr[i] + arr[j] + arr[k]) == sum ){
                              count++;
                    }
                }
            }
        }
        System.out.println(count);

    }
}
