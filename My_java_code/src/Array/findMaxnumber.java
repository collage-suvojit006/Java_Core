package Array;

public class findMaxnumber {
    public static void main(String[] args) {
        int arr[] = {1,2,34,56,7,89,2,12};
        int maxValue = Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++){
            if(maxValue<arr[i]){
                maxValue = arr[i];

            }
        }
        System.out.println("The Max element is : " + maxValue);
    }
}
