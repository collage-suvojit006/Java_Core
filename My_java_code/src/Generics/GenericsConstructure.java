package Generics;

public class GenericsConstructure {

      public <T> GenericsConstructure(T value){
          System.out.println("The is the Generics Constructure : "+ value);
      }

    public static void main(String[] args) {
        GenericsConstructure genericsConstructure = new GenericsConstructure(100);
        GenericsConstructure genericsConstructure1 = new GenericsConstructure("Hello");
        GenericsConstructure genericsConstructure2 = new GenericsConstructure(12.4556);

    }

}
