package SOLID.OCP.GoodCode;

public class CreditCard implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Paid using Credit Card :"+amount);
    }
}
