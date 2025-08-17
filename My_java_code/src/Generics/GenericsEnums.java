package Generics;

enum Operation {
    ADD , SUBTRACT , MULTIPLY , DIVIDE;

    public  <T extends  Number> double apply(T a , T b){
          switch (this){
              case ADD ->{
                  return a.doubleValue() + b.doubleValue();
              }
              case SUBTRACT -> {
                  return  a.doubleValue()  - b.doubleValue();
              }
              case MULTIPLY -> {
                  return a.doubleValue() * b.doubleValue();
              }
              case DIVIDE-> {
                  return a.doubleValue() / b.doubleValue();
              }
              default -> {
                  System.out.println("You chose the wrong operation !!");
                  return 0;
              }
          }
    }
}
public class GenericsEnums {

    public static void main(String[] args) {
       double result = Operation.ADD.apply(12,34);
        System.out.println(result);

        result  = Operation.SUBTRACT.apply(23.5,5);
        System.out.println(result);
        result  = Operation.MULTIPLY.apply(23.5,5);
        System.out.println(result);

        result = Operation.DIVIDE.apply(10 ,2);
        System.out.println(result);

    }
}
