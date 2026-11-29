package notificationsystem;

public abstract class NotificationDecorator implements Notification {

    private Notification notificationWrap;

    /**
     * Default constructor for the notification
     */
    public NotificationDecorator() {

    }

    /**
     * Constructor for the Decorator for testing
     * @param notificationWrap The notification to wrap it in
     */
    public NotificationDecorator(Notification notificationWrap) {
        this.notificationWrap = notificationWrap;
    }

    /**
     * Sends the notification via the method and does it recursivly for the other ones
     * @param message The message to send
     */
    @Override
    public void sendNotification(String message) {
        if (notificationWrap != null) {
            notificationWrap.sendNotification(message);
        }
    }

    /**
     * Sets the notification to wrap this in
     * @param notificationWrap The notification to wrap it in
     */
    public void setNotificationWrap(Notification notificationWrap) {
        this.notificationWrap = notificationWrap;
    }

    /**
     * Retrieves the name of the notification type
     * @return The name of the notification type
     */
    public abstract String getName();
}




