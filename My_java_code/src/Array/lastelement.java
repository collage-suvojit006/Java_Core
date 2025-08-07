package Array;

public class lastelement {
    static  int lastaccroce(int[] arr ,int tergeat){
       int index=-1;
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]==tergeat){
                index = i;
                break;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int arr[] = {5,6,5,3,5,4};
        int result = lastaccroce(arr,5);
        System.out.println(result);


    }
}
