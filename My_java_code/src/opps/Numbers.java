package opps;

public class Numbers {
    private int a;
    private int b;

    //setter mathod
     public void setA(int a){
         this.a=a;
     }
     public void setB(int b){
         this.b=b;
     }
     //getter Mathod
    public void sum(){
        System.out.println((a+b));


    }
    public void sub(){
        System.out.println(a-b);
    }

    public static void main(String[] args) {
        Numbers obj = new Numbers();

        obj.setA(15);
        obj.setB(10);
        obj.sum();
        obj.sub();
    }

}
