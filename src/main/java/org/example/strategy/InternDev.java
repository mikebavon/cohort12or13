package org.example.strategy;

public class InternDev implements InternServiceI {
    @Override
    public void register() {
        System.out.println("DEV INTERVIEW");
    }
}
