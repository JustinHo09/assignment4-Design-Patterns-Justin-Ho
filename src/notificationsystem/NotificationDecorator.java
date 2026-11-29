package notificationsystem;

public abstract class NotificationDecorator implements Notification {

    private Notification notificationWrap;

    public NotificationDecorator() {

    }

    public NotificationDecorator(Notification notificationWrap) {
        this.notificationWrap = notificationWrap;
    }

    @Override
    public void sendNotification(String message) {
        if (notificationWrap != null) {
            notificationWrap.sendNotification(message);
        }
    }

    public void setNotificationWrap(Notification notificationWrap) {
        this.notificationWrap = notificationWrap;
    }

    public abstract String getName();
}




