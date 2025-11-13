package org.example.ejercicio2;

import org.example.ejercicio2.notification.EMailNotificaction;
import org.example.ejercicio2.notification.SMSNotification;

public class NotificationVisitor {

    public void accept(EMailNotificaction email){
        System.out.println("Sending EMail to " + email.getRecipient() + " with message: " + email.getMessage());
    }

    public void accept(SMSNotification sms){
        System.out.println("Sending SMS to " + sms.getRecipient() + " with message: " + sms.getMessage());
    }
}
