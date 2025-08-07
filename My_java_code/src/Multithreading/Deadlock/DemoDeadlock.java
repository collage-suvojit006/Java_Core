package Multithreading.Deadlock;
class Pen {
       public synchronized  void writeWithPenPaper(Paper paper){
           System.out.println(Thread.currentThread().getName() + " Pen and " + this.getClass().getName()+" trying to write a paragraph");
           paper.finishWriting();
       }

       public  synchronized void  finishWriting(){
           System.out.println("Finish the writing using Pen and " + this.getClass().getName());
       }
}

class Paper {
       public  synchronized  void writhWithPaperPen(Pen pen){
           System.out.println(Thread.currentThread().getName() + " Paper and " + this.getClass().getName() + " trying to write a paragraph");
           pen.finishWriting();
       }

       public synchronized void finishWriting(){
           System.out.println("Finish the writing using Paper and " + this.getClass().getName());
       }

}

class  Task1 implements  Runnable{
    private  Paper paper;
    private  Pen pen;

    Task1(Paper paper, Pen pen){
        this.paper =paper;
        this.pen = pen;
    }

    @Override
    public  synchronized void  run(){

    }
}

class Task2 implements  Runnable {

  private  Paper paper;
  private  Pen pen;

     Task2(Paper paper , Pen pen){
       this.paper = paper;
       this.pen = pen;
   }

    @Override
    public void run() {
          paper.writhWithPaperPen(pen);

    }
}



public class DemoDeadlock {

    public static void main(String[] args) {
       Paper paper = new Paper();
       Pen pen = new Pen();

       Thread t1 = new Thread(new Task1(paper, pen),"Thread-1 ");
       Thread t2 = new Thread( new Task2(paper,pen),"Thread-2");

       t1.start();
       t2.start();
    }
}
