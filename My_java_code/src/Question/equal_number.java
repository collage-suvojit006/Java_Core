package Question;

public class equal_number {

    public static void EqualElement(int[] arr ){
        int count=0 , len = arr.length;

        int mid = len/2;

        for(int i=0;i<len;i++){
            while (arr[i]<arr[mid]){
                arr[i] += 1;
                count++;
            }

            while(arr[i]> arr[mid]){
                arr[i] -= 1;
                count++;
            }
        }



        for(int i : arr){
            System.out.print(i+" ");
        }

        System.out.println("\nnumber of operation : " + count);
    }


    public static void main(String[] args) {
        int[] arr = {1,2,3,4,10,6,7,9};

        EqualElement(arr);
    }
}
