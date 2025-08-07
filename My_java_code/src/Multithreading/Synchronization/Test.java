package Multithreading.Synchronization;

public class Test {
    public static void main(String[] args) {
            Counter counter = new Counter();
               MyThread t1 = new MyThread(counter);
               MyThread t2 = new MyThread(counter);  // one object shear by two thread

               t1.start();
               t2.start();

               try{
                   t1.join();
                   t2.join();    // wait for finish the treades
               }catch (Exception e){
                   System.out.println(e);
               }

           System.out.println("Total count : " + counter.getCount());
    }
}
