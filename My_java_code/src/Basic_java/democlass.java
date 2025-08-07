package Basic_java;
class calculetor{
    public  int add(int a, int b){
        return  a+b;
    }
}
public class democlass {
    public static void main(String[] args) {
          calculetor x = new calculetor();
          int result =x.add(2,4);
        System.out.println(result);
    }
}
