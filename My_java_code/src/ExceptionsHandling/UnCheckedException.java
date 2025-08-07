package ExceptionsHandling;
import  opps.Static.Student;

public class UnCheckedException {
    public static void main(String[] args) {
        int[]arr1 = {10,20,30,40};
        int[] arr2 = {1,2,0,4};

        for(int i=0;i<5;i++){
          try{
              System.out.println(exceptionType(arr1[i],arr2[i]));
          }catch (IndexOutOfBoundsException e){
              System.out.println(e);
          }
        }
        System.out.println("Program Run successfully 💫");
    }
    public static  int  exceptionType(int x , int y){
        try{
            Student student = null;
            student.setName("xyz");
            return  x / y;
        }
//        catch (Exception e){
//            System.out.println(e);  // higher level class that why can not put in the top
//            // System.out.print("devide ny 0 is not possible return : ");
//            return -1;
//        }
//        catch (NullPointerException e){
//            System.out.println(e);
//            return -1;
//        }
//        catch (ArithmeticException e){
//            System.out.println(e);
//            return -1;
//        }
        catch (Exception e){
            System.out.println(e);
            return  -1;
        }
    }

}
