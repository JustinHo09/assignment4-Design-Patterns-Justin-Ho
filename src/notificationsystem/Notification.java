package notificationsystem;

public interface Notification {

    /**
     * Sends a notification via the method
     * @param message The message to send
     */
    public void sendNotification(String message);
}
