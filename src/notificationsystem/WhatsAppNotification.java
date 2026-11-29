package notificationsystem;

public class WhatsAppNotification extends NotificationDecorator{

    private final String name = "WHATSAPP";

    public WhatsAppNotification() {

    }

    public WhatsAppNotification(Notification notificationWrap) {
        super(notificationWrap);
    }

    @Override
    public void sendNotification(String message) {
        super.sendNotification(message);
        System.out.println("WHATSAPP Notification Sent: " + message);
    }


    @Override
    public String getName(){
        return name;
    }
}
