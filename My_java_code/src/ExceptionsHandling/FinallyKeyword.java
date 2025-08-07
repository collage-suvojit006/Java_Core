package ExceptionsHandling;

public class FinallyKeyword {
    public static void main(String[] args) {
        divide(1,1);

    }


    public static int divide(int a , int b){
        try{
            System.out.println("Inside the try block");
            return a/b;
        } catch (Exception e) {
            System.out.println("Exception caught :" + e);
            return  -1;
        }
        finally {
            System.out.println("inside the finally block ");
        }
    }
}
