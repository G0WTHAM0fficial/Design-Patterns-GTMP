package SOLID.OCP.GoodCode;

public class UPI implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Paid using UPI :"+amount);
    }
}
