package Generics;

import java.util.ArrayList;

public class WildCardGenerics {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(14);
        list.add(20);
        list.add(38);
        list.add(78);
        ArrayList<Integer> list1 = new ArrayList<>();
        copy(list,list1);
        printArrayList(list1);
       // System.out.println(getFrist(list));  // 14
        printArrayList(list);

        ArrayList<?> list2 = new ArrayList<Integer>();
       // list2.add(18); /// not add value

    }

    public static  <T>  T getFrist(ArrayList<T> list){  ///  write Operation
        return list.get(0);
    }

    public static void  printArrayList(ArrayList<?> list){  ///  the is the only read method
          for( Object i : list ){       ///  so
              System.out.print(i + " ");
          }
        System.out.println();
    }

    public  static  <T>  void copy(ArrayList<T> source , ArrayList<T> destination ){
            for(T element : source){
                destination.add(element);
            }
    }
}
