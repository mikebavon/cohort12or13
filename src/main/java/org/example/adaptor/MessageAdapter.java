package org.example.adaptor;

public class MessageAdapter implements SmsService{

    private EmailService emailService;

    public MessageAdapter(EmailService emailService){
        this.emailService = emailService;
    }

    @Override
    public void sendSms(String textMessage) {
        emailService.sendEmail(textMessage, "FORWARDED FROM TEXT");
    }
}
