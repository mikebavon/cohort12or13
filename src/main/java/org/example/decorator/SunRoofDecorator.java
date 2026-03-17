package org.example.decorator;

public class SunRoofDecorator extends CarDecorator{

    public SunRoofDecorator(Car car) {
        super(car);
    }

    public String getDescription() {
        return car.getDescription() + ", sunroof";
    }

    public double getCost() {
        return car.getCost() + 1000;
    }
}
