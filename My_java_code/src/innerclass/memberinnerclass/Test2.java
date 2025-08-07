package innerclass.memberinnerclass;

public class Test2 {
    public static void main(String[] args) {
        Car2 car2 = new Car2("BMW");
        Enginer2 enginer2 = new Enginer2(car2);

        enginer2.start();
        enginer2.stop();
    }
}
