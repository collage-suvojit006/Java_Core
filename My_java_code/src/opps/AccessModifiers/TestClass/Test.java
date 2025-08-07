package opps.AccessModifiers.TestClass;

import opps.AccessModifiers.AllClass.Animal;
import opps.AccessModifiers.AllClass.Cat;
import opps.AccessModifiers.AllClass.Dog;
import opps.Constructor;
import opps.OOPS;


public class Test {
    public static void main(String[] args) {
        Animal obj = new Animal();
        Cat cat = new Cat();
        cat.heyHello();
       //cat.privateMathod(); Mathod can not access
        cat.name = "mini";
        cat.age = 4;
        Tiger tiger = new Tiger();
        tiger.ProtectedClass();  // access thesame package  proceted Mathod
        tiger.getsleep();  // not a dricated access


        ///  Static keyword

        Dog.sayByy();  // call the mathod but not crated object
       // Dog dog = new Dog();  /// not crated Dog object bacuse is constructor is privated

    }


}