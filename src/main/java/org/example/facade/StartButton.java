package org.example.facade;

public class StartButton {

    private Battery battery;

    private Starter starter;

    private FuelPump fuelPump;

    public StartButton(){
        battery = new Battery();
        starter = new Starter();
        fuelPump = new FuelPump();

    }

    public void startEngine(){
        battery.on();
        starter.crank();
        fuelPump.pump();
        System.out.println("Car is ready to drive!!");
    }
}
