package org.example.adaptor;

public class EmailService{

    public void sendEmail(String message, String subject){
        System.out.println("Subject: " + subject + ", Email Content: " + message);
    }
}
