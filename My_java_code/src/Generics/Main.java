package  Generics;


///  Generics types allow to you crated class , interface , method  with placeholders (type parameters )
/// for the data types thay will work for youpublic class Main {

 public class Main{
    public static void main(String[] args) {

        Box<Integer> box = new Box<>();  /// now the class is Type safe
        box.setValue(10);
        System.out.println(box.getValue());

        Integer integer = box.getValue(); /// do not need the type casting
        System.out.println(integer);

        //String str = (String) box.getValue();  //throw  ClassCastException
       // System.out.println(str);






    }
}
