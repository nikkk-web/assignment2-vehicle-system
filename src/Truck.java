public class Truck extends Vehicle {
    private final double capacity; // tonnes
    private final int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        getEngine().start();
        System.out.println(getBrand() + " truck: diesel engine started");
    }

    @Override
    public void stopEngine() {
        getEngine().stop();
        System.out.println(getBrand() + " truck: diesel engine shut down");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity + " t, Axles: " + numAxles);
    }
}
