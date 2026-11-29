package notificationsystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class NotificationSystemTest {

    private NotificationSystem system;

    @BeforeEach
    void setUp() {
        system = new NotificationSystem();
        system.enableNotification(new EmailNotification());
        system.enableNotification(new SMSNotification());
        system.enableNotification(new SlackNotification());
        system.enableNotification(new WhatsAppNotification());
    }

    @Test
    void send(){
        system.sendNotification("Hey Test");
    }

    @Test
    void remove(){
        system.disableNotification("SMS");
        system.sendNotification("Hey Test Remove");
    }

    @Test
    void removeThenAdd(){
        system.disableNotification("SMS");
        system.sendNotification("Hey Test Remove");
        system.disableNotification("WHATSAPP");
        system.enableNotification(new SMSNotification());
        system.sendNotification("Hey Test Add");
    }

    @Test
    void history(){
        system.sendNotification("Hey Test Remove");
        system.sendNotification("Hey Test Add");
        system.sendNotification("Hey Test Please");
        system.getHistory();
    }

}