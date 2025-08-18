package Generics;

///  three class one interface that implement by one class
/// three class are one - Signal Number represent
/// two - custom type created
/// three - show the list of different elements

import java.util.Arrays;

///  interface
interface  ContainerBox<T> {
    public void setValue(T value);

    T getValue();
}

  ///  Box class
  class ElementBox<T> implements ContainerBox<T>{
     private T item;

     public  ElementBox(T item){
          this.item= item;
      }

      @Override
      public  void setValue(T value){
          this.item = value;
      }

      @Override
      public  T getValue(){
          return  item;
      }

      public void display(){
          System.out.println("Value : " + item);
      }
  }

  class ShowElement{
      public  <T> void printArray(T [] list){
           for(Object o : list){
               System.out.print(o + " ");
           }
          System.out.println();

      }

      public    <T extends  Number> double sumOfArray(T[] list ){
          double sum = 0;
          for(T num : list){
              sum += num.doubleValue();
          }
          return  sum;
      }

      public  <T extends  Comparable<T>> void sortArray(T[] arr){
          Arrays.sort(arr);
          System.out.println("Sort : ");

          for(T element : arr){
              System.out.print(element+ " ");
          }
          System.out.println();
      }
  }

  class Student<K ,V>{
      private K id;
      private  V name;

      Student(K id , V name){
          this.id = id ;
          this.name = name;
      }

      @Override
      public  String toString(){
          return "Student id :" + id + " Student Name : "  + name;
      }

  }

public class MiniProject {

    public static void main(String[] args) {
        ElementBox<Integer> integerElementBox = new ElementBox<>(10);
        integerElementBox.display();

        ElementBox<String> stringElementBox = new ElementBox<>("Banty");
        stringElementBox.display();

        ElementBox<Student> studentElementBox  = new ElementBox<>(new Student<>(20, "Suvojit Monal"));
        studentElementBox.display();
        ShowElement element = new ShowElement();

        Integer[] arr = {2,4,5,6,7,10};
        System.out.println("Integer Array:-");
        element.printArray(arr);
        double v = element.sumOfArray(arr);
        System.out.println("Sum of the Array : " + v);

        String[] str = {"Banty" , "sudip","chayan" , "Sanju" , " Anupum"};
        System.out.println("String Array :- ");
        element.printArray(str);





    }
}
