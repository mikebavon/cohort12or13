package org.example.strategy;

public class PesaLinkPayment implements PaymentService{
    @Override
    public void processPayment(double amount) {
        System.out.println("Sent through pesa link: " + amount);
    }
}
