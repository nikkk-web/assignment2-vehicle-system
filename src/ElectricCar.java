/** Multi-level inheritance: ElectricCar -> Car -> Vehicle. */
public class ElectricCar extends Car {
    private final int batteryKwh;

    public ElectricCar(String brand, int year, int doors, int batteryKwh) {
        super(brand, year, doors, "Electric");
        this.batteryKwh = batteryKwh;
    }

    @Override
    public void startEngine() {
        getEngine().start();
        System.out.println(getBrand() + " electric car: motor powered on silently");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery: " + batteryKwh + " kWh");
    }
}
