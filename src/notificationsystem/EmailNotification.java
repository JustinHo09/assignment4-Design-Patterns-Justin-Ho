package notificationsystem;

public class EmailNotification extends NotificationDecorator{

    private final String name = "EMAIL";

    public EmailNotification() {

    }

    public EmailNotification(Notification notificationWrap) {
        super(notificationWrap);
    }

    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("Email Notification Sent: " + message);
    }


    @Override
    public String getName(){
        return name;
    }

}
