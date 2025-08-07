package Multithreading.LemdaExpression;

public class Basic {
    public static void main(String[] args) {
//        Runnable runnable = new Runnable() {
//            @Override
//            public void run() {
//               for(;;){
//                   System.out.println("Hello World ❤️❤️");
//               }
//            }
//        };

        Runnable runnable = () -> {System.out.println("Hello World ");};

        Thread thread = new Thread(runnable);



    }
}
