package org.example.strategy;

public class InternQa implements InternServiceI {
    @Override
    public void register() {
        System.out.println("QA Interview");
    }
}
