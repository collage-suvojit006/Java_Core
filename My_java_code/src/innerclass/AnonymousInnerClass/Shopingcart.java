package innerclass.AnonymousInnerClass;

public class Shopingcart {
    private  double totalAmount;
    public Shopingcart(double totalShoping){
        this.totalAmount = totalShoping;
    }

    public void processPayment(Payment paymentMathod){
        paymentMathod.payment(totalAmount);
    }


}
