package opps.AccessModifiers.TestClass;

public class OneObject {
    public static void main(String[] args) {
        School.getInstance();  // created one object of the school
        School.getInstance();
    }
}
