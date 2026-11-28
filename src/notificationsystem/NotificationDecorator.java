package notificationsystem;

public abstract class NotificationDecorator implements Notification {

    private Notification notificationWrap;

    public NotificationDecorator(Notification notificationWrap) {
        this.notificationWrap = notificationWrap;
    }

    @Override
    public void sendNotification(String message) {
        notificationWrap.sendNotification(message);
    }
}
