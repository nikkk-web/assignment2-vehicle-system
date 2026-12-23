/** Abstract base class for all vehicles. */
public abstract class Vehicle {
    private final String brand;
    protected final int year;      // visible to subclasses
    private final Engine engine;   // composition: created and owned by the vehicle
    private Driver driver;         // aggregation: created outside, may be shared

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.engine = new Engine();
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    protected Engine getEngine() {
        return engine;
    }

    public void displayDriver() {
        if (driver == null) {
            System.out.println(brand + ": no driver assigned");
        } else {
            System.out.print(brand + " -> ");
            driver.displayDriverInfo();
        }
    }
}
