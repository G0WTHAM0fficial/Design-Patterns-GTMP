package SOLID.OCP.BadCode;

public class PaymentProcessor {
    public void paymentProcess(String paymentMethod, double amount){
        if(paymentMethod.equals("CreditCard")){
            //other business logics skipped focusing only on structure
            System.out.println("Paid using CreditCard :"+amount);
        }
        else if (paymentMethod.equals("DebitCard")) {
            System.out.println("Paid using DebitCard :"+amount);
        }
        else if(paymentMethod.equals("UPI")){
            System.out.println("Paid using UPI :"+amount);
        }
        //from the same class only we need to extend if we need any other gateway needed. so we use different classes to extend
        else {
            throw new IllegalArgumentException("Payment Gateway not vaild, choose other to pay");
        }
    }
}
