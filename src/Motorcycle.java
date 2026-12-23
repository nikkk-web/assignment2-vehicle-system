public class Motorcycle extends Vehicle {
    private final boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        getEngine().start();
        System.out.println(getBrand() + " motorcycle: engine kick-started");
    }

    @Override
    public void stopEngine() {
        getEngine().stop();
        System.out.println(getBrand() + " motorcycle: engine switched off");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
