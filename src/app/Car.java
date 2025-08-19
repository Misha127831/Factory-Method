package app;

public class Car implements Transport {
    @Override
    public void move() {
        System.out.println("Авто - їде дорогою.");
    }

    @Override
    public String name() {
        return "Car";
    }
}