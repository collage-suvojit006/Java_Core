package Multithreading.Synchronization;

public class Counter {
    private  int count = 0;

    public  synchronized   void   increment(){   /// synchronized use to ensure only one thread access one resource or object at a time (mutail excutation)
        count++;

//        synchronized (this){    cricle section of the code
//            count++;       the is block of synchronized that so only one thread use the block at a time 
//        }
    }

    public int getCount(){
        return count;
    }
}
