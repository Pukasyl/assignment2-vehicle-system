/**
 * A driver. One Driver object can be shared by many vehicles (aggregation):
 * the driver exists independently and is not destroyed with a vehicle.
 */
public class Driver {

    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = (name == null || name.isBlank()) ? "Unknown" : name;
        this.licenseNumber = (licenseNumber == null) ? "N/A" : licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " (license " + licenseNumber + ")");
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
}
