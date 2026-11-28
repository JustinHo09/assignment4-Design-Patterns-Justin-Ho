package notificationsystem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SMSNotificationTest {

    private Notification notificationWrap;


    @Test
    void sendNotificationAll() {
        notificationWrap = new SMSNotification(new EmailNotification(
                new SlackNotification( new BasicNotification())));
        notificationWrap.sendNotification("Hello World!");
    }

    @Test
    void sendNotificationDiffOrder() {
        notificationWrap = new SlackNotification(new EmailNotification(
                ( new BasicNotification())));
        notificationWrap.sendNotification("Hello World!");
    }
}