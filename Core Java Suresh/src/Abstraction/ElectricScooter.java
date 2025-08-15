package Abstraction;

public class ElectricScooter implements SmartVehicle{
    @Override
    public void startVehicle() {
        System.out.println("Started vehicle electric scooter");
    }

    @Override
    public void stopVehicle() {
        System.out.println("stopped vehicle electric scooter");
    }

    @Override
    public void displaySpeed() {
        System.out.println("Display Speed of electric scooter");
    }

    public static void main(String[] args) {
        SmartVehicle ElectricScooter=new ElectricScooter();
        ElectricScooter.startVehicle();
        ElectricScooter.displaySpeed();
        ElectricScooter.stopVehicle();
        System.out.println("-------------");
        SmartVehicle car=new Car();
        car.startVehicle();
        car.displaySpeed();
        car.stopVehicle();
        System.out.println("----------------");
        SmartVehicle Bike=new Bike();
        Bike.startVehicle();
        Bike.displaySpeed();
        Bike.stopVehicle();
    }
}
