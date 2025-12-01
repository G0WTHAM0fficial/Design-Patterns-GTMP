package Payment_Service;

public class UPI implements PaymentMethod{
    String UPIid;
    public UPI(String UPIid){
        this.UPIid=UPIid;
    }
    @Override
    public void pay() {
        System.out.println("Making Payment via UPI :"+UPIid);
    }
}
