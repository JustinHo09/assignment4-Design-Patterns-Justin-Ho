package notificationsystem;

public class EmailNotification extends NotificationDecorator{

    private final String name = "EMAIL";

    /**
     * Default constructor for the notification used for the wrapping
     */
    public EmailNotification() {

    }

    /**
     * Constructor for the wrapping used for testing
     * @param notificationWrap The notification to wrap it in
     */
    public EmailNotification(Notification notificationWrap) {
        super(notificationWrap);
    }

    /**
     * Sends the notification via email
     * @param message The message to send
     */
    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("Email Notification Sent: " + message);
    }


    /**
     * Retrieves the name of the notification
     * @return The name of the notification
     */
    @Override
    public String getName(){
        return name;
    }

}
