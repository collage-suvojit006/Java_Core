package Array;

public class arrayCountElement {
   static int   countelment(int[] arr,int terget ){
       int count =0;
       for(int i =0;i<arr.length;i++){
             if(arr[i] == terget){
                  count++;
             }
         }
       return  count ;

   }
    public static void main(String[] args) {

        int[]  arr = {2,1,1,1,3};
       int result =  countelment(arr,1);
        System.out.println("The terget element is repert in : " + result);

    }
}
