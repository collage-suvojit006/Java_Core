package Generics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UpperLowerBoundation {

    public static void main(String[] args) {
       List<? extends  Number> numbers =Arrays.asList(1,2,55,6,3,8);
       //numbers.add(10); // not add because the type is not define
        //numbers.add(null); // but you can add null but throw exception in arithemith operation

        List<? super  Integer> numbers2 = Arrays.asList(1,2,55,6,3,8);
       // numbers2.add(20);  /// add data because  in the case you know what type of element add so it not throw any error

        System.out.println(sum(numbers));
        printNumbers(numbers2);  // number2 all so use super range  but number use the lowr class 

    }
    /// upper Bound
    public  static  double sum(List<? extends  Number> numbers){
        double sum = 0;

        for(Number i : numbers){
            sum+=i.doubleValue();
        }
        return  sum;
    }

    ///  Lower Bound
    public static  void printNumbers(List<? super  Integer> list){
        for(Object o : list){
            System.out.print(o+ " ");
        }
    }
}
