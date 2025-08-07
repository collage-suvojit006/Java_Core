package opps.FourPiler;
  // run time polymorphism
 class Author{
     private  String name;
       void bookName(){
           System.out.println("I have a write two books ");
       }
       void authoname(){
           System.out.println("Authod name is xyz");
       }

  }
  class  book1 extends  Author{
      @Override
    public   void bookName(){
           System.out.println("Ths is the frist book ");
       }
     public  void  getBook(){
         System.out.println("Name : Interstaler ");
      }
  }


  class  Book2 extends Author {
     @Override
      void bookName(){
           System.out.println("Ths is the secend book");
          }



  }

public class Polymorphism {
    public static void main(String[] args) {
        Author book = new book1();

        book.bookName();
       // ((book1) book).getBook(); // ✅ Works because we cast to book1   (not the optimal ans )
       // book.getBook();  not access the mathod

        if (book instanceof book1) {  // instanceoof is a keyword in java to check the actual type of an object at runtime
            ((book1) book).getBook();
        }



    }

}
