package Function;

public class mulFun {
    public static void fun1(){
        System.out.println("I am in Function 1");
        fun2();
    }

    public static void fun2(){
        System.out.println("Iam in function 2");
        fun3();
    }
    public static void fun3(){
        System.out.println("In in function 3");
    }

    public static void main(String[] args) {
        System.out.println("Iam in main function");
        fun1();
        System.out.println("Yo YO ");
        fun2();
        fun3();
    }
}
