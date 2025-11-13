package org.example.ejercicio2.notification;

import org.example.ejercicio2.NotificationVisitor;

public class SMSNotification implements Notification {
    @Override
    public String getRecipient() {
        return "";
    }

    @Override
    public String getMessage() {
        return "";
    }

    @Override
    public void send(NotificationVisitor visitor) {
        visitor.accept(this);
    }
}
