package org.example.ejercicio2;

import org.example.ejercicio2.notification.Notification;

import java.util.List;

public class NotificationService {
    private NotificationVisitor visitor = new NotificationVisitor();

    private void sendBatch(List<Notification> notificationList){
        for(Notification notification : notificationList){
            notification.send(visitor);
        }
    }
}
