package innerclass.AnonymousInnerClass;

public class Test {
    public static void main(String[] args) {
        Shopingcart shopingcart = new Shopingcart(1000);
//        CriditedCard criditedCard = new CriditedCard();
//        shopingcart.processPayment(criditedCard);

      // implement the interface
        shopingcart.processPayment(new Payment() {
            @Override
            public void payment(double amount) {
                System.out.println("Paid " + amount + " using Credit Card");
            }
        });

    }
}
