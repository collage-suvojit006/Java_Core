package opps.FourPiler.Abstraction;

public abstract class Animal {
    public abstract void seyHello();
    public abstract String setName();

    public void sleep(){
        System.out.println("zzz...");
    }
    protected int  age = 29;
}
