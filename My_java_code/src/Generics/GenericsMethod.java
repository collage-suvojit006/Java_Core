package Generics;

public class GenericsMethod {
    public static void main(String[] args) {
       Integer[] arr = { 1,2,34,5,11,90};
       String[] arr2 = {"Hello" ,"world " , "java" , "python "};
       printArray(arr);
       printArray(arr2);


    }

    public  static  <T> void printArray(T[] array){

        for(T element : array){
            System.out.print(element + " ");
        }

        System.out.println();
    }
}
