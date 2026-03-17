package org.example.observer;

import java.util.Date;

public class EmailObserver implements Observer{
    @Override
    public void sendNotification(String message) {
        System.out.println("Email Sent: " + message + " : done at: " + new Date());
    }
}
