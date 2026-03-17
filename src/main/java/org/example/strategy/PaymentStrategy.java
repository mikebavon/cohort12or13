package org.example.strategy;

public class PaymentStrategy {

    private PaymentService paymentService;

    public PaymentStrategy(PaymentService paymentService){
        this.paymentService = paymentService;
    }

    public  void processPayment(double amount){
        paymentService.processPayment(amount);
    }
}
