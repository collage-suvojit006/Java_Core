package Array;

public class arrayPassbyValue {
    public   static  void printarray(int[] arr){
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public  static  void changearray(int []arr){
           arr[0]=0;
           arr[2]=46;

    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,6,8};
        System.out.println("Print the original Array ");
        printarray(arr);
        changearray(arr);

        System.out.println("print after changing array ");
        printarray(arr);  // changes are show becouse as the parameter we send the arr frist element address

    }
}
