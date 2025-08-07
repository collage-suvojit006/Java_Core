package Interfacess.abstacated;



public class Test {
    public static void main(String[] args) {
         Dog dog = new Dog();

         dog.eat();
         dog.sleeping();
        System.out.println(dog.getpi());
        System.out.println(Dog.PI);
        System.out.println(Animal.PI);
        // static mathod not access by the object
        /// what is stasic mathod ?
//        A static method in an interface is a method with a body, but unlike default methods,
//                it cannot be overridden by implementing classes. It belongs to the interface itself
//                not to the objects.
        Animal.info();


        // default mathod is access define in Animal help of object
        dog.run();


    }
}
