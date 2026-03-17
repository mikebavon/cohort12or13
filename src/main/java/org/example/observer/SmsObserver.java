package org.example.observer;

import java.util.Date;

public class SmsObserver implements Observer{
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Sent: " + message + " : done at: " + new Date());
    }
}
