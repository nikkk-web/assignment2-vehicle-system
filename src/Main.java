public class Main {
    public static void main(String[] args) {
        Driver aliya = new Driver("Aliya", "KZ-102938");
        Driver daniyar = new Driver("Daniyar", "KZ-564738");

        Vehicle car = new Car("Toyota", 2022, 4, "Petrol");
        Vehicle motorcycle = new Motorcycle("Ural", 2018, true);
        Vehicle truck = new Truck("KamAZ", 2020, 15.0, 3);
        Vehicle electricCar = new ElectricCar("Tesla", 2024, 4, 75);

        car.setDriver(aliya);
        motorcycle.setDriver(daniyar);
        truck.setDriver(daniyar);   // one driver, several vehicles
        // electricCar has no driver: shows safe null handling

        Vehicle[] vehicles = {car, motorcycle, truck, electricCar};

        System.out.println("=== Vehicles ===");
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println();
        }

        System.out.println("=== Drivers ===");
        for (Vehicle v : vehicles) {
            v.displayDriver();
        }
    }
}
