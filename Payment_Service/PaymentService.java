package Payment_Service;

import java.util.HashMap;

public class PaymentService {
    //store+make payments

    HashMap<String,PaymentMethod>pms; //pm-payment methods - store here

    public PaymentService() {
        pms=new HashMap<>(); //this constructor creates new entries for user details in main method
    }
   public void addPaymentMethod(String name,PaymentMethod pm){ //add details from user/client
        pms.put(name,pm);
   }
   public void makePayment(String name){
        PaymentMethod pmobj=pms.get(name);
        pmobj.pay();//runtime polymorphism
   }

    
}
