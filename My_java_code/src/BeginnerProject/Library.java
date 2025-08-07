package BeginnerProject;

public class Library {
    private Book[] books;
    private  int count;

      public  Library(int size){
          books = new Book[size];
          count = 0;
      }

      // add a book to the library
      public  void addBook(Book b) {
          if (count < books.length) {
              books[count] = b;
              count++;
              System.out.println("Book added successfully");
          } else {
              System.out.println("Libary is full Cannot add  more books.");
          }

      }

      public  void ShowallBooks(){
           if(count == 0){
               System.out.println("Libary have no Books");
               return;
           }
           else {
                  for(int i =0 ;i<count;i++){
                      books[i].displayinfo();
                      System.out.println("--------------------------------------------------------------------");
                  }
           }
      }

      public Book  ScarchBook(String title){
            for(int i =0;i<count;i++){
                     if(books[i].getTitle().equalsIgnoreCase(title)){

                         return books[i];
                     }
            }
            return  null;
      }

}
