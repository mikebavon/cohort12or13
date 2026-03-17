package org.example.observer;

import java.util.Date;

public class WhatsappObserver implements Observer{
    @Override
    public void sendNotification(String message) {
        System.out.println("Whatsapp Sent: " + message + " : done at: " + new Date());
    }
}
