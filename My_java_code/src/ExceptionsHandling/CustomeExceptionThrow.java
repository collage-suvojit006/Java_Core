package ExceptionsHandling;

  class MyException extends  Exception{
    public  MyException(String massage){
        super(massage);
    }

}
public class CustomeExceptionThrow {
      static  void testException(int number) throws  MyException{
          if(number<0){
              throw new MyException("Number must be positive");
          }
      }

      public  static void  main(String[] args){
          try{
              testException(-8);
          }catch (MyException e){
              System.out.println(e.getMessage());
          }

          System.out.println("program is running..... ");
      }

}
