package notificationsystem;

public class SMSNotification extends NotificationDecorator{

    private final String name = "SMS";

    /**
     * Default Constructor for the notification
     */
    public SMSNotification() {

    }

    /**
     * Constructor for the notification that wraps it used for testing
     * @param notificationWrap The notification type to write it in
     */
    public SMSNotification(Notification notificationWrap) {
        super(notificationWrap);
    }

    /**
     * Sends the notification via SSM
     * @param message The message to send
     */
    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("SMS Notification Sent: " + message);
    }

    /**
     * Retrieves the name of the message type
     * @return THe name of the notification system.
     */
    @Override
    public String getName(){
        return name;
    }
}
