package SOLID.SRP.BadCode;

public class Invoice {
    // [ related features to this class
    double amount;
    public Invoice(double amount){
        this.amount=amount;
    }
    //generate invoice
    public void genarateInvoice(double amount){
        System.out.println("Amount of the bill :"+amount);
    }
    // ]

    //--bad to have non related features in same class eg : save bill,send bill to mail
    //[ we don't implement this kind of features to this class which methods have separate class
    public void saveBill(){
        System.out.println("Bill Saved to Database!");
    }
    public void sendEmail(){
        System.out.println("Bill send to customer through email!");
    }
    //]

}
