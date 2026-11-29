package notificationsystem;

public class SMSNotification extends NotificationDecorator{

    private final String name = "SMS";

    public SMSNotification() {

    }

    public SMSNotification(Notification notificationWrap) {
        super(notificationWrap);
    }

    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("SMS Notification Sent: " + message);
    }

    @Override
    public String getName(){
        return name;
    }
}
