package Payment_Service;
public class Client {
    public static void main(String[] args) {
        PaymentService ps=new PaymentService();
        ps.addPaymentMethod("Creditcardgp",new CreditCard(1234,"mastercardgp173"));
        ps.addPaymentMethod("DebitCardgp",new DebitCard(5678,"Rupaygpgp173"));
        ps.addPaymentMethod("UPI",new UPI("9026150261@sbi"));
        ps.addPaymentMethod("Walletgp",new Wallet());
try{
        ps.makePayment("Creditcardgp");
        ps.makePayment("DebitCardgp");
        ps.makePayment("UPI");
        ps.makePayment("Walletgp");
} catch (Exception e) { //suppose some addpayment name is wrong eg: UP instead of UPI  - ps.makePayment("UP");
    System.out.println("Something went wrong!!");
}

    }
}