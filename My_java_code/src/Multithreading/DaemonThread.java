package Multithreading;

public class DaemonThread extends  Thread{
    @Override
    public void run() {
        while (true){
            System.out.println("Daemon thread is running");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

        }
    }


    public static void main(String[] args) {
        DaemonThread t1 = new DaemonThread();

        t1.setDaemon(true);  // Mack a Background Thread
        t1.start();

        System.out.println("Main Method is running ");
        try {
            Thread.sleep(4000);  //main method sleep for 3 second
        }catch (Exception e){
            System.out.println(e);
        }

        System.out.println("Main method is finished ");

    }
}
