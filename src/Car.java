/** A passenger car. Direct subclass of Vehicle. */
public class Car extends Vehicle {

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); // constructor chaining: Vehicle initialises brand and year
        this.doors = doors;
        this.fuelType = (fuelType == null) ? "Unknown" : fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car " + brand + ": turn the key, engine starts (" + fuelType + ").");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + brand + ": engine switched off.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // reuse the superclass output, then add Car details
        System.out.println("  Type: Car, doors: " + doors + ", fuel: " + fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public String getFuelType() {
        return fuelType;
    }
}
