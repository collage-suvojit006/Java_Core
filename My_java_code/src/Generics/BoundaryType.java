package Generics;

import opps.Numbers;

public class BoundaryType<T extends Number> {   ///  write a condition that the Generics placeholder allow only
/// the placeholder must be extends   the Number class
    private T value;

    public void setValue(T value){
        this.value = value;
    }

    public T getvalue(){
        return value;
    }


    public static void main(String[] args) {
       // BoundaryType<String> = new BoundaryType<>();   /// String not Extend the Number Class

        BoundaryType<Integer>  obj = new  BoundaryType<>();
    }

}
