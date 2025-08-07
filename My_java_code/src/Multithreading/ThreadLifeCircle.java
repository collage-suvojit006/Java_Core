package Multithreading;
//New – Thread is created but not started.
//
//Runnable – start() is called, thread is ready to run.
//
//Running – CPU picks the thread and runs run() method.
//
//Waiting/Blocked/Timed Waiting – Thread is paused, waiting, or blocked (e.g., sleep(), wait(), join()).
//
//Terminated (Dead) – Thread has finished or stopped.


public class ThreadLifeCircle extends  Thread{
    @Override
    public void run() {
        System.out.println("MY THREAD RUNNING ");

        try {
            Thread.sleep(2000);
            System.out.println("working t1...");                              /// Pause the t1 thread
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }


    }

    public static void main(String[] args) throws InterruptedException {
             ThreadLifeCircle  t1 = new ThreadLifeCircle();  /// new state
              System.out.println(t1.getState());   /// NEW

               t1.start();  // call tthe start method so the thread become a runnable state
        System.out.println(t1.getState());  /// RUNNABLE


        ///  the java runnable == running
        ///(runnable == waiting for cpu time or resource )
        ///  (running == running on the  cpu)

        ///  for example main thread is running because the main method created a new theard and print the display

         System.out.println(Thread.currentThread().getState());  /// main method state is runnable = running

        Thread.sleep(100);  // Pause the main method.
        System.out.println(Thread.currentThread().getState()+" "+ Thread.currentThread().getName());   /// check the main method State after the pause it the result seen after 1000 millisecond

       System.out.println(t1.getState());  /// sleep the thread t1 for 2 second and the state is TIME_WAITING

        t1.join();

        System.out.println(t1.getState());



    }
}
