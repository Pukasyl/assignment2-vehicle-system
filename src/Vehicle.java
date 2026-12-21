/**
 * Abstract superclass for every vehicle in the system.
 * It cannot be instantiated directly: subclasses must define how the engine
 * starts and stops, while common data and behaviour live here.
 */
public abstract class Vehicle {

    // protected: visible to subclasses (and to classes in the same package)
    protected String brand;
    protected int year;

    // private: only Vehicle itself touches the field; others use getDriver()/setDriver()
    private Driver driver;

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

    // ----- association with Driver -----
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    /**
     * Default (package-private) access: no modifier, so it is visible only
     * to classes in the same package (Main, tests), not to outside code.
     * Null-safe: prints a message if no driver is assigned.
     */
    void displayDriver() {
        if (driver == null) {
            System.out.println("Driver: no driver assigned to " + brand);
        } else {
            driver.displayDriverInfo();
        }
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }
}
