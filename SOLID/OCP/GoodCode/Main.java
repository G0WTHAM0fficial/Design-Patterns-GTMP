package SOLID.OCP.GoodCode;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();
        //using  to inherit the paymentMethod interface to call creditcard class
        PaymentMethod ccobj = new CreditCard();
        processor.processPayment(ccobj, 800000);
    }
}
