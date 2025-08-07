package Multithreading;

public class Yield extends  Thread {

    @Override
    public void run(){
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + "Is Running ");
            Thread.yield();  // switch them in frast
        }
    }

    public static void main(String[] args) {
        Yield t1 = new Yield();
        Yield t2 = new Yield();


        t1.start();
        t2.start();

    }
}
