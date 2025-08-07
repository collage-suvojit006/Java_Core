package opps;
// Base class A
class A {
    String name;
    int age;

    // Constructor of class A
    A(String name, int age) {
        this.name = name;  // Assign name
        this.age = age;    // Assign age
        System.out.println("Hello, I am a Class A Constructor!");
    }

    // Method in class A
    void fun() {
        System.out.println("I have a function in class A");
    }

    // Another method in class A
    void eat() {
        System.out.println("Eat something");
    }
}

// Subclass B that inherits from A
class B extends A {
    String nickname;

    // Constructor of class B
    B(String name, int age, String nickname) {
       // super(name, age); // Calling parent class constructor
        this.nickname = nickname; // Assign nickname
        System.out.println("Hello, I am from Class B constructor");
       super (name ,age);

    }

    // Overriding the fun() method from class A
    @Override
    void fun() {
        System.out.println("I have a function in class B");
    }

    // Method to demonstrate use of super to call parent method
    void display() {
        super.fun(); // Calls fun() from class A
        eat();       // Calls eat() from class A (not overridden, so no need to use super)
    }

    // Method to print info about the object (name and age is a proparty of the class A and nickname is the propaty of the class B)
    void printInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Nickname: " + nickname);
    }
}

// Main class with main method
public class SuperKeyword {
    public static void main(String[] args) {
        // Creating object of class B and passing values
        B obj = new B("Minu", 5, "Puse");  // name and age for class A constructor

        obj.fun();        // Calls overridden fun() method from class B
        obj.display();    // Calls display method to show super usage
        obj.printInfo();  // Prints all object data
    }
}
