package org.example;

import org.example.adaptor.*;
import org.example.adaptor.EmailService;
import org.example.decorator.BasicCar;
import org.example.decorator.Car;
import org.example.decorator.CruiseControlDecorator;
import org.example.decorator.SunRoofDecorator;
import org.example.facade.Battery;
import org.example.facade.FuelPump;
import org.example.facade.StartButton;
import org.example.facade.Starter;
import org.example.observer.NotificationSubject;
import org.example.strategy.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        //PayPalService paypal = new PayPalService();
        //MpesaService mpesa = new PaypalAdapter(paypal);
        //mpesa.pay(BigDecimal.valueOf(100));

        /*EmailService email = new EmailService();
        SmsService sms = new MessageAdapter(email);
        sms.sendSms("This is our message to be emailed!!!");

        KcbService kcb = new KcbService();
        EquityService equity = new PesaLink(kcb);
        equity.sendMoney(800.00);*/

/*        Car car = new BasicCar();
        System.out.println(car.getDescription() + " " + car.getCost());

        car = new SunRoofDecorator(car);
        System.out.println(car.getDescription() + " " + car.getCost());

        car = new CruiseControlDecorator(car);
        System.out.println(car.getDescription() + " " + car.getCost());*/

       /* StartButton startButton = new StartButton();
        startButton.startEngine();*/

/*    PaymentStrategy paymentStrategy = new PaymentStrategy(new MpesaPayment());
    paymentStrategy.processPayment(400);

    paymentStrategy = new PaymentStrategy(new PesaLinkPayment());
    paymentStrategy.processPayment(6000);

    paymentStrategy = new PaymentStrategy(new VisaPayment());
    paymentStrategy.processPayment(20000);*/

        NotificationSubject notifications = new NotificationSubject();
        notifications.notify("Payment Complete");


    }
}