package Abstraction;

public class Bike implements SmartVehicle{
    @Override
    public void startVehicle() {
        System.out.println("Started vehicle Bike");
    }

    @Override
    public void stopVehicle() {
        System.out.println("stopped vehicle Bike");
    }

    @Override
    public void displaySpeed() {
        System.out.println("Display Speed of Bike");
    }
}
