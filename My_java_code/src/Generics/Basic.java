package Generics;

import java.util.ArrayList;

public class Basic {
    public static void main(String[] args) {
        ///  before the Generics
        ArrayList list  = new ArrayList();
        list.add("Hello ");    /// before the Generics  it not define any one type add in the
        list.add(123);         /// arraylist(dynamic) so it not safety Thread  and need to store
        list.add(12.4);       /// explicity type casting it in not the right way so in java 5
                             ///  intuduce the Generics that solve the problem
        list.add('a');
        list.add(false);

        Object o = list.get(0);   // it return a object type data because object store all type of data
        String st = (String) list.get(0);   /// it show  a error  type cast it
       // String str = (String) list.get(1); /// The line Throws a exception ClassCastException


        ///  after Generics

        ArrayList<String> list1 = new ArrayList<>();
        list1.add("hello");
        /// list1.add(123)  it throw  a error only same type data store
        list1.add("world");
        System.out.println(list1.get(0));


    }
}
