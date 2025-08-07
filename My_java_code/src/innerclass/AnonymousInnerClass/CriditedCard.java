package innerclass.AnonymousInnerClass;

public class CriditedCard implements  Payment{
    @Override
    public void payment(double amount) {
        System.out.println("Paid " + amount + " using Credit Card");
    }
}
