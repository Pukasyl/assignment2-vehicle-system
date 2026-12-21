/**
 * Abstract superclass for every vehicle in the system.
 * It cannot be instantiated directly: subclasses must define how the engine
 * starts and stops, while common data and behaviour live here.
 */
public abstract class Vehicle {

    // protected: visible to subclasses (and to classes in the same package)
    protected String brand;
    protected int year;

    /**
     * @param brand manufacturer name (null/blank falls back to "Unknown")
     * @param year  production year
     */
    public Vehicle(String brand, int year) {
        this.brand = (brand == null || brand.isBlank()) ? "Unknown" : brand;
        this.year = year;
    }

    // ----- abstract methods: every concrete vehicle must implement them -----
    public abstract void startEngine();

    public abstract void stopEngine();

    // ----- concrete method: shared by all subclasses -----
    public void displayInfo() {
        System.out.println("Vehicle info: " + brand + ", year " + year);
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }
}
