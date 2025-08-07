package Array;

public class chackSortedArray {
   static boolean chackArrayisSorted(int[] arr){
       boolean flag =false;
       for(int i =0,j=1;j<arr.length;i++,j++) {
           if (arr[i] <= arr[j]) {
               flag = true;
           } else {
               flag = false;
           }
       }
       return flag;
   }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7};
        if(chackArrayisSorted(arr)){
            System.out.println("Array is sorted ");
        }
        else{
            System.out.println("Array is not sorted");
        }
    }
}
