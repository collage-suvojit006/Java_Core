package Array;

import java.util.Arrays;

public class shallowCoppyArrayDeepCoppy {
  public   static  void printarray(int[] arr){
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
         int arr[] = {2,3,45,6,8,5};
        System.out.println("Print the Array1 : ");
        printarray(arr);

        //tring to copy the old a array at arr2
        int arr2[] = arr;  // (shallow coppy)not assing the arr element assing the array1 address into array2
        arr2 = arr.clone();//1st mathod (Deep coppy) allocated new memory in heap not indecated the array1 it is new array
        arr2 = Arrays.copyOf(arr,arr.length);  //2th mathod od deep coppy
        System.out.println("Print the array2: ");
        printarray(arr2);

        arr2[0]=0;
        arr2[1]=10;  // changing array2 but effected the array1 allso
        System.out.println("print the array2 after changes :");
        printarray(arr2);

        System.out.println("Agin print the array 1");
        printarray(arr);  // created a



    }
}
