package ExceptionsHandling;

public class BuiltInExceptionThrow   {
    public static void main(String[] args) {
        try {
            checkAge(16);  // Try with different values to test
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
         // checkAge(15); show the exception
    }

    public static void checkAge(int age) throws  Exception {
        if (age < 18) {
            throw new ArithmeticException( "Age should be 18 or older!");
        } else {
            System.out.println("Access granted.");
        }
    }
}

