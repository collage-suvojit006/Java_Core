package innerclass.memberinnerclass;

public class Test {
    public static void main(String[] args) {
        Car car = new Car("Tata SUV");
        Car.Engine engine  = car.new Engine();
        Car.Engine.EnginePart enginePart = engine.new EnginePart();

        engine.start();

        engine.stop();

        enginePart.setcolor("red");
        System.out.println(enginePart.getcolor());

        Car.Engine.EnginePart.StaticMthod();


    }
}
