package Abstraction;

public class Car implements SmartVehicle{
    @Override
    public void startVehicle() {
        System.out.println("Started vehicle car");
    }

    @Override
    public void stopVehicle() {
        System.out.println("stopped vehicle car");
    }

    @Override
    public void displaySpeed() {
        System.out.println("Display Speed of car");
    }
}
