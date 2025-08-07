package Multithreading;

public class PriorityThreadSet extends Thread{

    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName() +  "  Priority :" + Thread.currentThread().getPriority()  + " i : " + i);
        }

        try{
            Thread.sleep(100);
        }catch (Exception e ){
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        PriorityThreadSet t1 = new PriorityThreadSet();
        PriorityThreadSet t2 = new PriorityThreadSet();
        PriorityThreadSet t3 = new PriorityThreadSet();


        t1.setName("LowPriorityThread");
        t2.setName("NormalPriorityThread");
        t3.setName("HighPriorityThread");


        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();





    }
}
