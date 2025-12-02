package SOLID.OCP.GoodCode;

public class PaymentProcessor {
    void processPayment(PaymentMethod pm, double amount){ //this method help to achieve runtime polymorphism
        pm.pay(amount);
    }
}
