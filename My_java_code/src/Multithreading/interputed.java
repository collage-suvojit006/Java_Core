package Multithreading;

public class interputed extends  Thread {
    @Override
    public void run() {
        try {
            sleep(1000);
            System.out.println("Running...");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted : " + e);
        }


    }

    public static void main(String[] args) {

        interputed t1 = new interputed();
        t1.start();

        t1.interrupt();  // Terminated the threated

    }
}
