package notificationsystem;

public class EmailNotification extends NotificationDecorator{

    public EmailNotification(Notification notificationWrap) {
        super(notificationWrap);
    }

    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("Email Notification Sent: " + message);
    }

}
