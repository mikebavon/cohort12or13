package org.example.observer;

import java.util.ArrayList;
import java.util.List;

public class NotificationSubject {

    private List<Observer> observers = new ArrayList<>();

    public NotificationSubject(){
        observers.add(new EmailObserver());
        observers.add(new SmsObserver());
        observers.add(new WhatsappObserver());
        observers.add(new FacebookNotification());
    }

    public void notify(String message){
        observers.forEach(observer -> observer.sendNotification(message));
    }

}
