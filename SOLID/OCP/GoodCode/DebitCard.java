package SOLID.OCP.GoodCode;

public class DebitCard implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Paid using DebitCard :"+amount);
    }
}
