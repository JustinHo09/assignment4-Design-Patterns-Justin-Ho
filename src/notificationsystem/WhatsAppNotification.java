package notificationsystem;

public class WhatsAppNotification extends NotificationDecorator{

    private final String name = "WHATSAPP";

    /**
     * Default Constructor for the notification
     */
    public WhatsAppNotification() {

    }

    /**
     * Sends the notification via Whatsapp
     * @param message The message to send
     */
    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("WHATSAPP Notification Sent: " + message);
    }


    /**
     * Retrieves the name of the notification type
     * @return The name of the notification type.
     */
    @Override
    public String getName(){
        return name;
    }
}
