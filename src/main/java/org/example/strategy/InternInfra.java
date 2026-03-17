package org.example.strategy;

public class InternInfra implements InternServiceI {
    @Override
    public void register() {
        System.out.println("INFRA Interview");
    }
}
