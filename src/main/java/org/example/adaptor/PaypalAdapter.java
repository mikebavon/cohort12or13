package org.example.adaptor;

import java.math.BigDecimal;

public class PaypalAdapter implements MpesaService {

    private PayPalService payPalService;

    public PaypalAdapter(PayPalService payPalService){
        this.payPalService = payPalService;
    }

    @Override
    public void pay(BigDecimal amount) {
        //adapt mpesa to paypal
        payPalService.sendPayment(amount.doubleValue());
    }
}
