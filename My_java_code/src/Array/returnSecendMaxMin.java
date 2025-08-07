package Array;

import java.util.Arrays;

public class returnSecendMaxMin {
    static  int[] SecendMaxMin(int[] arr ){
        Arrays.sort(arr);
        int[] result ={arr[1],arr[arr.length-2]}; // return the secend smalles and largest number
        return  result;
    }

    public static void main(String[] args) {
        int arr[] = {2,3,4,6,8,9,5,6,8,99,33};
        int[] result = SecendMaxMin(arr);
        System.out.println("Secend large number :" + result[0] + "\n Secend Smalles number : " + result[1]);
    }
}
