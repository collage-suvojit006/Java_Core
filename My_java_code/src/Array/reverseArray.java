package Array;

import java.util.Scanner;

public class reverseArray {
    public static void main(String[] args) {

        int[] arr = {12,3,45,6,7,83,45,6,43,45,67};
//
       reverseArray(arr);


    }

    static  void reverseArray(int[] arr){
          for(int i=0, j = arr.length-1;i!=j;i++,j--){
              int temp = arr[i];
              arr[i]=arr[j];
              arr[j] = temp;
          }
          for(int element : arr){
              System.out.print(" " +element);
          }
    }
}
