package org.example.strategy;

public class VisaPayment implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println("card swiped amount: " + amount);
    }
}
