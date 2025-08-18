package CollectionsFramework.ListPackage;

///  unlike the  fixed size array  the arraylist can grow and shrink as element
///  are added & removed This Dynamic resize is achieved by creating a new array when
///  the array is full then created a new big size array and then copy the old elements to the new array
///  first when any arraylist is created the capacity is 10 (the internal array size is 10 ) when array is full the incress the size in multiple the old array size * 1.5 time
///  capacity = the size of the internal array  || size = number of element in the ArrayList

import java.util.*;

public class DemoArrayList {
    public static void main(String[] args) {
        ArrayList<Integer>  list = new ArrayList<>();    /// the is the dynamic type of array that can automaticaly incress the size of the array that implement the List interface

        list.add(12); // in index 0
        list.add(23);
        list.add(90);
        list.add(38);
        list.add(60);
        list.add(10);

        System.out.println(list.get(0));
        System.out.println(list.isEmpty());   // check it is empty
        System.out.println(list.subList(0,3));  /// return the copy od sublist to staring index to input index
        System.out.println(list.contains(10)); /// return ture or false if the valu in not contain
        System.out.println(list.getFirst());  /// return the index 0 element
        System.out.println(list.getLast());  /// return the last element
        System.out.println(list.reversed());  /// return a reversed clone

        list.remove(2);//  remove the 2 index element and move the other element to one index
        list.remove(Integer.valueOf(10)); // remove by value
        list.add(2,12);  /// input the elenent at the index a Shift right  this index  element to one index
        list.set(3,56);  /// replace the index element to this one




        for(int i = 0 ;i<list.size();i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
//        System.out.println();
//        for(int x : list){
//            System.out.print(x + " ");
//        }

       /// System.out.println(list);   // return by the toString Mathod


        List<String> list1 = new ArrayList<>(20);
        System.out.println(list1.getClass().getName());

        List<String> list2 = Arrays.asList("rohit","banty","sudip","krian" ,"chayan");  /// return a fixed size array only can replace it
        System.out.println(list2.getClass().getName());
       // list2.add("pritom");  /// cannot add element the type of array list
        list2.set(1,"suvojit");
        System.out.println(list2);

        String[] arr = {"howrah" , " kolkata", "hogley " , "Behala"};
        List<String> list3 = Arrays.asList(arr); /// same as list 2
        ///  Creating a new list and pass a paramethe the list you can add data in the list
        List<String> list4 = new ArrayList<>(list3);
        list4.add("Begnan");
        System.out.println(list4);


        List<Integer> list5 = List.of(1,3,4,5,6,8); /// return a fixed size array in the case you even not replace the element
        // list4.set(2,68);  /// show exception

        List<Integer> list6 = new ArrayList<>();
        list6.add(90);
        list6.add(68);
        list6.addAll(list5); /// pass a collection to add multiple value
        Collections.sort(list6);  /// sort the list
        System.out.println(list6);



    }
}
