package Array;

public class secendMax {
    public static void main(String[] args) {
        int arr[] = {1,3,5,16,9,5,2,9};

        int Max = Integer.MIN_VALUE;
        int secendmax = 0 ;

        for(int i =0 ;i<arr.length;i++){
            if(arr[i] > Max){
                secendmax = Max;
                Max = arr[i];
            }
            else if(arr[i] > secendmax && arr[i] != Max){
                secendmax = arr[i];
            }
        }

        System.out.println("Frist Max :" + Max + "\n Secend Max  : " + secendmax) ;


    }
}
