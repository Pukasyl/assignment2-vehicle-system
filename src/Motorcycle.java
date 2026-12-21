/** A motorcycle. Direct subclass of Vehicle. */
public class Motorcycle extends Vehicle {

    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle " + brand + ": press the kick/electric starter, engine roars.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + brand + ": engine cut off.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("  Type: Motorcycle, sidecar: " + (hasSidecar ? "yes" : "no"));
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }
}
