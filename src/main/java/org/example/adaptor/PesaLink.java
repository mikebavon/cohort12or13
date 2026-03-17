package org.example.adaptor;

public class PesaLink implements EquityService{

    private KcbService kcbService;

    public PesaLink(KcbService kcbService){
        this.kcbService = kcbService;
    }

    @Override
    public void sendMoney(double amount) {
        kcbService.sendMoney(amount);
    }
}
