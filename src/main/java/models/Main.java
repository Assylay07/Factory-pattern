package models;

public class Main {
    public static void main(String[] args) {
        VehicleFactory LexusFactory = new LexusVehicleFactory();
        Car Lexuscar = LexusFactory.createCar();
        Motorcycle Lexusmotorcycle = LexusFactory.createMotorcycle();
        Lexuscar.drive();
        Lexusmotorcycle.run();

        VehicleFactory BMWFactory = new BMWVehicleFactory();
        Car BMWcar = BMWFactory.createCar();
        Motorcycle BMWmotorcycle = BMWFactory.createMotorcycle();
        BMWcar.drive();
        BMWmotorcycle.run();
        System.out.println();
    }
}