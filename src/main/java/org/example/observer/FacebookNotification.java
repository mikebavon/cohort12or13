package org.example.observer;

import java.util.Date;

public class FacebookNotification implements Observer{
    @Override
    public void sendNotification(String message) {
        System.out.println("Facebook: post message - " + message + " time: " + new Date());
    }
}
