package SOLID.DIP.GoodCode;

public class Main {
    public static void main(String[] args) {
        NoficationService ns=new NoficationService(new SMSService());
        ns.SendNotification("OTP 0122");
    }
}
//WE MAY EXTEND WITHOUT DEPEND THE HIGH LEVEL MODULE NOTIFICATIONSERVICE HERE AFTER.