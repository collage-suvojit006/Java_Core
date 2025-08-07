package Array;

public class varargs {
//    Varargs allows a method to accept zero or more arguments of a specific type.
//    It's a cleaner way to handle an unknown number of inputs without overloading methods or passing arrays manually.
//
//    returnType methodName(datatype... variableName) {
//        // method body
//    }
//    The ... means the method can accept any number of that data type (even zero).

    public static void main(String[] args) {
        System.out.println(Sum(4,4,6,8,90,7));
    }
    static  int Sum(int ...numbers){
        int sum = 0;
        for(int number : numbers){
            sum+=number;
        }
        return sum;

    }

}
