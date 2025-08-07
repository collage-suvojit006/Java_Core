package opps;

// This is a class named 'useConstructor' which demonstrates different types of constructors
class useConstructor {
    String name;  // Instance variable to store name
    int age;      // Instance variable to store age

    // 👇 Default Constructor (no parameters)
    useConstructor() {
        System.out.println("I am the default constructor");
        // Setting default values
        name = "Suvojit Mondal";
        age = 18;
    }

    // 👇 Parameterized Constructor (takes name and age as input)
    useConstructor(String name, int age) {
        System.out.println("I am a parameterized constructor");
        // Using 'this' keyword to refer to the current object's variables
        this.name = name;
        this.age = age;
    }

    // 👇 Copy Constructor (takes another object of same class and copies its data)
    useConstructor(useConstructor s) {
        System.out.println("I am from copy constructor");
        this.name = s.name;
        this.age = s.age;
    }

    // 👇 Method to display the values of name and age
    public void displayinfo() {
        System.out.println("Name : " + this.name);
        System.out.println("Age : " + this.age);
    }
}

// 👇 This is the main class containing the main method
public class Constructor {
    public static void main(String[] args) {

        // 👇 Creating object using Default Constructor
        useConstructor obj1 = new useConstructor();
        obj1.displayinfo(); // Displaying values set by default constructor

        System.out.println(); // Just to separate the outputs

        // 👇 Creating object using Parameterized Constructor
        useConstructor obj2 = new useConstructor("Banty Mondal", 19);
        obj2.displayinfo(); // Displaying values set by parameterized constructor

        System.out.println(); // Just to separate the outputs

        // 👇 Creating object using Copy Constructor (copying obj2)
        useConstructor obj3 = new useConstructor(obj2);
        obj3.displayinfo(); // Displaying copied values
    }
}
