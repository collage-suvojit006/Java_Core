package Function;

public class overLoadedMethods {
   //overloaded methods = methods that share same name but different perameter

    public static void main(String[] args) {
        System.out.println(add(3,50,8,50));
    }
    static  int add(int a , int b){
        return a+b;
    }

    static  int add(int a , int b, int c){
        return a+b+c;
    }
    static  int add(int a , int b,int c,int d){
        return a+b+c+d;
    }
}
