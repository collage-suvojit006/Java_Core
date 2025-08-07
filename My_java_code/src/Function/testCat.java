package Function;
import opps.Cat;
public class testCat {
    public static void main(String[] args) {
        Cat a = new Cat();
        a.name ="mini";
        System.out.println(a.name);
         mackCatNameUpperCase(a);
      //  System.out.println(cat.name);  //
        System.out.println(a.name);

    }
    public static  void mackCatNameUpperCase(Cat cat){
        cat.name = cat.name.toUpperCase();
        System.out.println(cat.name);

    }
}
