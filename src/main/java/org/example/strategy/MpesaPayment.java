package org.example.strategy;

public class MpesaPayment implements PaymentService {

    @Override
    public void processPayment(double amount) {
        System.out.println("MPESA SENT: " + amount);
    }
}
