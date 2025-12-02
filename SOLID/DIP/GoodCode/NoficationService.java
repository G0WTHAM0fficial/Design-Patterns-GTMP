package SOLID.DIP.GoodCode;

public class NoficationService {
    private NotificationChannel NC;

    public NoficationService(NotificationChannel NC) {
        this.NC = NC;
    }
    void SendNotification(String msg){
        NC.send(msg);
    }
}
