package Multithreading;

public class MyThread implements   Runnable {
    @Override
    public void run() {
       for(; ;){
           System.out.println("world 🌎 " + Thread.currentThread().getName());
       }
    }
}
