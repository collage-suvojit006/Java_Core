package BeginnerProject;

public class Book {
    private String title;
    private String author;
    private double price;
    private boolean isborrow=false;

    ///  Set the prarameter pass by the user (satter mathod) // Constructor to set book details when a new Book object is created
    public Book(String title , String author , double price){
        this.title = title;
        this.author = author;
        this.price = price;

    }

    public void borrowedBook(){
        if(!isborrow){
            isborrow = true;
            System.out.println(title + "has bin Borrwed ");
        }
        else{
            System.out.println(title + "is allready Borrw ");
        }
    }

    public void returnBook(){
        isborrow = false;
        System.out.println(title + " has been returned.");
    }

    public String getTitle(){
        return  title;
    }

    public double getPrice(){
        return price;
    }
    public String getAuthor(){
        return author;
    }
    public boolean getisBorrow(){
        return  isborrow;
    }
    public void displayinfo(){
        System.out.println("Book Name : " + title + "\n Author : " +author + "\nPrice : " + price + "\nisBorrow : " + isborrow);
    }
}
