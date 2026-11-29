package notificationsystem;

import java.util.ArrayList;
import java.util.HashMap;

public class NotificationSystem {

    private Notification notification;
    private HashMap<String,NotificationDecorator> approvedNotifications;
    private ArrayList<String> history;

    /**
     * This is the constructor for the notification system and initializes all the data structures.
     */
    public NotificationSystem() {
        this.notification = new BasicNotification();
        this.approvedNotifications = new HashMap<>();
        history = new ArrayList<>();
    }

    /**
     * Enables a notification type for the user to be sent.
     * @param notificationWrap The notification type to add
     */
    public void enableNotification(NotificationDecorator notificationWrap) {
        if(!approvedNotifications.containsKey(notificationWrap.getName())) {
            approvedNotifications.put(notificationWrap.getName(), notificationWrap);
            constructNotifications();
        }
    }

    /**
     * Builds the notification chain and wrapping structure
     */
    private void constructNotifications(){
        Notification notify = new BasicNotification();
        for (String s : approvedNotifications.keySet()) {
            approvedNotifications.get(s).setNotificationWrap(notify);
            notify = approvedNotifications.get(s);
        }
        notification = notify;
    }

    /**
     * Disables the notification type
     * @param notificationName The name of the notification type to disable
     */
    public void disableNotification(String notificationName) {
        if(approvedNotifications.containsKey(notificationName)) {
            approvedNotifications.remove(notificationName);
            constructNotifications();
        }else{
            System.out.println("Notification: " + notificationName + " Not Found");
        }
    }

    /**
     * Sends the message to all the notification
     * @param message The message to send
     */
    public void sendNotification(String message) {
        notification.sendNotification(message);
        history.add(message + "\tChannel(s): " + approvedNotifications.keySet());
    }

    /**
     * Gets the history of the messages sent and the notification systems used for them
     * @return A String with the entire notification history
     */
    public String getHistory(){
        String result = "";
        for(String s : history){
            System.out.println(s);
            result += "\n"+ s;
        }
        return result;
    }

}
