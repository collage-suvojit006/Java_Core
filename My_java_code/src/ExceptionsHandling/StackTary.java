package ExceptionsHandling;

public class StackTary {
    public static void main(String[] args) {
       try{
           level1();
       }catch (Exception e){
           System.out.println(e);
          e.printStackTrace();
//           StackTraceElement[] stackTraceElements = e.getStackTrace();
//           for(StackTraceElement i : stackTraceElements){
//               System.out.println(i);
//           }
       }

    }
    public static void level3(){
        int[] arr = new int[5];
        arr[5] = 10;
    }
    public  static  void level2(){
        level3();
    }
    public  static  void level1(){
        level2();
    }
}
