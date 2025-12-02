package SOLID.DIP.BadCode;

public class NotificationService {
    private EmailService es;
    private SMSService ss;
    NotificationService(){
        this.es=new EmailService();
        this.ss=new SMSService();
    }
    void notifyEmail(String msg){
        System.out.println(msg);
    }
    void notifySMS(String msg){
        System.out.println(msg);
    }

    /*suppose we need to add whatsapp notification we created
    new methods,and modify the constructor,declare new class variables so which is not good practice*/

 //notification service - highlevel module EmailService & SMSservice low level module here low level module depend on high level module

}
