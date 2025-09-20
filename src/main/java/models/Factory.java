package models;

interface Car{
    void drive();
}

interface Motorcycle{
    void run();
}

class LexusCar implements Car{
    public void drive() {
        System.out.println("Driving Lexus Car");
    }
}

class BMWCar implements Car{
    public void drive() {
        System.out.println("Driving BMW Car");
    }
}

class LexusMotorcycle implements Motorcycle{
    public void run() {
        System.out.println("Running Lexus Motorcycle");
    }
}

class BMWMotorcycle implements Motorcycle{
    public void run() {
        System.out.println("Running BMW Motorcycle");
    }
}

interface VehicleFactory{
    Car createCar();
    Motorcycle createMotorcycle();
}

class LexusVehicleFactory implements VehicleFactory{
    public Car createCar() {
        return new LexusCar();
    }

    public Motorcycle createMotorcycle() {
        return new LexusMotorcycle();
    }
}

class BMWVehicleFactory implements VehicleFactory{
    public Car createCar() {
        return new BMWCar();
    }

    public Motorcycle createMotorcycle() {
        return new BMWMotorcycle();
    }
}








