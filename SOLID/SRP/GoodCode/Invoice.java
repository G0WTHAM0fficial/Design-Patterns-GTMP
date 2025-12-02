package SOLID.SRP.GoodCode;

public class Invoice {
    // [ related features to this class
    double amount;

    public Invoice(double amount) {
        this.amount = amount;
    }

    //generate invoice
    public void genarateInvoice(double amount) {
        System.out.println("Amount of the bill :" + amount);
    }
}
// ]
