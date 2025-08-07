package Multithreading;

public class Main {
    public static void main(String[] args) {
       ///  created a object of the my thread  class

        MyThread obj = new MyThread();

        Thread thread = new Thread(obj);
        thread.start();



        for( ; ;){
            System.out.println("Hello👋🏻 form " + Thread.currentThread().getName());
        }


        // two thread run at tne Simultaneously.
    }
}
