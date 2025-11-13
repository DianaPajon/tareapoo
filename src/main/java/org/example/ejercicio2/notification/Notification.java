package org.example.ejercicio2.notification;

import org.example.ejercicio2.NotificationVisitor;

public interface Notification {
    public String getRecipient();
    public String getMessage();
    public void send(NotificationVisitor visitor);
}
