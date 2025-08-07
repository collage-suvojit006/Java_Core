package opps.FourPiler.Abstraction;

public class Cat extends Animal{
   String name;
    Cat(String name){
        this.name = name;
   }
    @Override
    public void seyHello() {
        System.out.println("moue moue !!");
    }

    @Override
    public String setName() {
        return name;
    }
}
