 class parent{
    void show(){
        System.out.println("Hello from parent class");
    }
}
class child extends  parent{
    child(){
        super.show();
        System.out.println("We are in child class ");
    }
    
}
public class MAIN {
    public static void main(String[] args) {
          child obj = new child();
    }
}
