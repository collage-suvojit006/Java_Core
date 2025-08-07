package Array;
import java.util.Arrays;
public class UniqueElementArray {
    public static int[] uniqueElement(int[] arr) {
        int size =arr.length;
        int[] temp = new int[size];
        boolean isUnique = true;
       int  UniqueCount =0;
       for(int i =0;i<size;i++){
           isUnique =true;
           for(int j =0;j<size;j++){
               if(i!=j && arr[i]==arr[j]){
                   isUnique = false;
                   break;
               }
           }
           if(isUnique){
               temp[UniqueCount] = arr[i];
               UniqueCount++;
           }
       }
       int[] result = new int[UniqueCount];
       for(int i =0;i<UniqueCount;i++){
           result[i] = temp[i];
       }
       return result;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,3,2};
        int result[] = uniqueElement(arr);
        for (int num : result){
            System.out.print(" " + num);
        }
    }
}

