package notificationsystem;

public class SMSNotification extends NotificationDecorator{

    public SMSNotification(Notification notificationWrap) {
        super(notificationWrap);
    }

    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("SMS Notification Sent: " + message);
    }
}
