package notificationsystem;

public class SlackNotification extends NotificationDecorator{

    public SlackNotification(Notification notificationWrap) {
        super(notificationWrap);
    }

    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("Slack Notification Sent: " + message);
    }
}
