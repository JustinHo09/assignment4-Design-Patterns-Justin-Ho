package notificationsystem;

public class SlackNotification extends NotificationDecorator{

    private final String name = "SLACK";


    /**
     * Default Constructor for the notification
     */
    public SlackNotification() {

    }

    /**
     * Constructor for the notification that wraps it used for testing
     * @param notificationWrap The notification to wrap in
     */
    public SlackNotification(Notification notificationWrap) {
        super(notificationWrap);
    }


    /**
     * Sends the notification via Slack
     * @param message The message to send
     */
    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("Slack Notification Sent: " + message);
    }

    /**
     * Gets the name of the notification being Slack
     * @return The name of the notification
     */
    @Override
    public String getName(){
        return name;
    }
}
