package SOLID.OCP.BadCode;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor ppobj=new PaymentProcessor();
        ppobj.paymentProcess("CreditCard",1500000);
    }
}
