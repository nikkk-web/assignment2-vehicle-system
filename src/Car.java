public class Car extends Vehicle {
    private final int doors;
    private final String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        getEngine().start();
        System.out.println(getBrand() + " car: " + fuelType + " engine started with a key turn");
    }

    @Override
    public void stopEngine() {
        getEngine().stop();
        System.out.println(getBrand() + " car: engine stopped");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors + ", Fuel: " + fuelType);
    }
}
