package ExceptionsHandling;

public class DemoException {
    public static void main(String[] args) {
        int[]arr1 = {10,20,30,40};
        int[] arr2 = {1,2,0,4};

        for(int i=0;i<arr1.length;i++){
            System.out.println(devide(arr1[i],arr2[i]));
        }
        System.out.println("Program Run successfully 💫");
    }
    public static  int  devide(int x , int y){
       try{
            return (x/y);
       }catch (ArithmeticException e){
           System.out.println(e);
           return  -1;
       }
    }
}
