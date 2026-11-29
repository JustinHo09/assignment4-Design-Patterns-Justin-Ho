package notificationsystem;

public class SlackNotification extends NotificationDecorator{

    private final String name = "SLACK";


    public SlackNotification() {

    }

    public SlackNotification(Notification notificationWrap) {
        super(notificationWrap);
    }


    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("Slack Notification Sent: " + message);
    }

    @Override
    public String getName(){
        return name;
    }
}
