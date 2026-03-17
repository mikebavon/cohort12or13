package org.example.decorator;

public class CruiseControlDecorator extends CarDecorator{

    public CruiseControlDecorator(Car car) {
        super(car);
    }

    public String getDescription() {
        return car.getDescription() + ", cruise control";
    }

    public double getCost() {
        return car.getCost() + 700;
    }
}
