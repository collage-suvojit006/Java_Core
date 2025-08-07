package Interfacess.abstacated;

public class Dog implements  Animal{
    @Override
    public void eat() {
        System.out.println("Dog Something eating...  ");
    }

    @Override
    public void sleeping() {
        System.out.println("zzz....");

    }
    public double getpi(){
        return  PI;
    }



}
