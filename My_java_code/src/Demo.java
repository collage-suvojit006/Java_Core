class Parent{
    public  int add(int a , int b ){
        return  (a+b);
    }

}

 class Child  extends  Parent {
     @Override
      public  int add (int a , int b){
          return (a-b);
      }
 }

public class Demo {
    public static void main(String[] args) {
          Parent obj = new Child();
        System.out.println(obj.add(2,3));
    }
}
