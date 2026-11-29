package notificationsystem;

import java.util.ArrayList;
import java.util.HashMap;

public class NotificationSystem {

    private Notification notification;
    private HashMap<String,NotificationDecorator> approvedNotifications;
    private ArrayList<String> history;

    public NotificationSystem() {
        this.notification = new BasicNotification();
        this.approvedNotifications = new HashMap<>();
        history = new ArrayList<>();
    }

    public void enableNotification(NotificationDecorator notificationWrap) {
        if(!approvedNotifications.containsKey(notificationWrap.getName())) {
            approvedNotifications.put(notificationWrap.getName(), notificationWrap);
            constructNotifications();
        }
    }

    private void constructNotifications(){
        Notification notify = new BasicNotification();
        for (String s : approvedNotifications.keySet()) {
            approvedNotifications.get(s).setNotificationWrap(notify);
            notify = approvedNotifications.get(s);
        }
        notification = notify;
    }

    public void disableNotification(String notificationName) {
        if(approvedNotifications.containsKey(notificationName)) {
            approvedNotifications.remove(notificationName);
            constructNotifications();
        }else{
            System.out.println("Notification: " + notificationName + " Not Found");
        }
    }

    public void sendNotification(String message) {
        notification.sendNotification(message);
        history.add(message + "\tChannel(s): " + approvedNotifications.keySet());
    }

    public String getHistory(){
        String result = "";
        for(String s : history){
            System.out.println(s);
            result += "\n"+ s;
        }
        return result;
    }

}
