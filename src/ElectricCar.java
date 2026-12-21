/**
 * BONUS: multi-level inheritance.
 * ElectricCar -> Car -> Vehicle
 * ElectricCar is a DIRECT subclass of Car and an INDIRECT subclass of Vehicle.
 */
public class ElectricCar extends Car {

    private int batteryKwh;

    public ElectricCar(String brand, int year, int doors, int batteryKwh) {
        super(brand, year, doors, "Electric"); // chains to Car, which chains to Vehicle
        this.batteryKwh = batteryKwh;
    }

    @Override
    public void startEngine() {
        // brand is protected in Vehicle, so it is reachable even two levels down
        System.out.println("ElectricCar " + brand + ": silent start, electric motor is ready.");
    }

    @Override
    public void stopEngine() {
        System.out.println("ElectricCar " + brand + ": motor off, regenerative braking idle.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // Car.displayInfo() -> Vehicle.displayInfo()
        System.out.println("  Battery: " + batteryKwh + " kWh");
    }
}
