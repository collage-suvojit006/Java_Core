package Interfacess.abstacated;

public interface Animal {
    public  abstract  void eat();
    public  abstract  void sleeping();
    public   static final double PI = 3.14;
    public  static  void info(){
        System.out.println("Hello for interface !!");   /// access by the inharited class

    }

     // access by the object
    public default  void run(){
        this.eat();
        System.out.println("Animal interface is  (default method )running !!");
    }


}
