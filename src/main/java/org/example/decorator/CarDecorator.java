package org.example.decorator;

public abstract class CarDecorator implements Car{

    protected Car car;

    public CarDecorator(Car car){
        this.car = car;
    }

    public String getDescription() {
        return car.getDescription();
    }

    public double getCost() {
        return car.getCost();
    }
}
