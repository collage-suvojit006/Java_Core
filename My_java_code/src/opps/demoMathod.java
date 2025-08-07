package opps;
class Mathods{
    public int add(int a , int b){
        return a+b;
    }
    public int add(int a, int b,int c){
        return a+b+c;
    }
    public int  sub(int a ,int b){
        return a-b;
    }
    public double  sub(double a ,int b){
        return a-b;
    }
}
public class demoMathod {

    public static void main(String[] args) {
        Mathods p = new Mathods();
       int r1 = p.add(2,3);
       double r2 = p.sub(2.0,1);
        System.out.println("Add : " + r1);
        System.out.println("Sub :" +r2);
    }
}
