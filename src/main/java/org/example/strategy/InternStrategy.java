package org.example.strategy;

public class InternStrategy {

    private InternServiceI strategy;

    public InternStrategy(InternServiceI strategy) {
        this.strategy = strategy;
    }

    public void registerAndOrient(){
        strategy.register();
        System.out.println("Do orientation");
    }
}
