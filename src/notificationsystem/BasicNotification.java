package notificationsystem;

public class BasicNotification implements Notification {

    /**
     * Sends the notification the basic default way
     * @param message The message to send
     */
    @Override
    public void sendNotification(String message) {
        System.out.println("Basic Notification: " + message);
    }
}
