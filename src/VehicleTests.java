/**
 * Minimal self-made tests (no external libraries needed).
 * Run: javac *.java && java VehicleTests
 */
public class VehicleTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // --- constructor chaining via super ---
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        check("Car: super() set brand", car.getBrand().equals("Toyota"));
        check("Car: super() set year", car.getYear() == 2020);
        check("Car: own fields set", car.getDoors() == 4 && car.getFuelType().equals("Petrol"));

        Motorcycle moto = new Motorcycle("Harley", 2018, true);
        check("Motorcycle: super() + own field", moto.getBrand().equals("Harley") && moto.hasSidecar());

        Truck truck = new Truck("Volvo", 2019, 18.5, 3);
        check("Truck: super() + own fields",
                truck.getYear() == 2019 && truck.getCapacity() == 18.5 && truck.getNumAxles() == 3);

        ElectricCar ev = new ElectricCar("Tesla", 2023, 4, 75);
        check("ElectricCar: indirect inheritance, fuel set by Car", ev.getFuelType().equals("Electric"));
        check("ElectricCar is a Car and a Vehicle", (Object) ev instanceof Car && (Object) ev instanceof Vehicle);

        // --- overridden methods run without errors, polymorphically ---
        Vehicle[] all = {car, moto, truck, ev};
        boolean ok = true;
        try {
            for (Vehicle v : all) {
                v.startEngine();
                v.displayInfo();
                v.stopEngine();
            }
        } catch (Exception e) {
            ok = false;
        }
        check("Array loop calls overridden methods without exceptions", ok);
        check("Array stores different vehicle types",
                all[0] instanceof Car && all[1] instanceof Motorcycle && all[2] instanceof Truck);

        // --- Driver <-> Vehicle relationships ---
        Driver d = new Driver("Alice", "KZ-1");
        car.setDriver(d);
        moto.setDriver(d);
        check("Vehicle stores its driver", car.getDriver() == d);
        check("One driver shared by many vehicles (aggregation)", car.getDriver() == moto.getDriver());

        // --- null safety ---
        Vehicle noDriver = new Truck(null, 2000, 1.0, 2);
        check("Null brand falls back to Unknown", noDriver.getBrand().equals("Unknown"));
        boolean safe = true;
        try {
            noDriver.displayDriver();
        } catch (NullPointerException e) {
            safe = false;
        }
        check("displayDriver() is null-safe", safe);

        System.out.println();
        System.out.println("Result: " + passed + " passed, " + failed + " failed");
        if (failed > 0) {
            System.exit(1);
        }
    }
}
