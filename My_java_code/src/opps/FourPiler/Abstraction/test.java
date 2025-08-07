package opps.FourPiler.Abstraction;

public class test {
    public static void main(String[] args) {
        Dog mydog = new Dog();
        mydog.seyHello();
        mydog.sleep();

        Cat mycat = new Cat("minu");
        mycat.seyHello();
        System.out.println(mycat.setName());

        System.out.println(mycat.age);
    }
}
