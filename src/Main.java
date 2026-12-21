/** Entry point: demonstrates polymorphism with an array of Vehicle objects. */
public class Main {

    public static void main(String[] args) {
        // 1. Create vehicles (different subclasses)
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2018, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 3);
        ElectricCar tesla = new ElectricCar("Tesla", 2023, 4, 75); // bonus: multi-level

        // 2. Create drivers
        Driver alice = new Driver("Alice Johnson", "KZ-123456");
        Driver bob = new Driver("Bob Smith", "KZ-654321");

        // 3. Assign drivers. Alice drives two vehicles (aggregation: one Driver, many Vehicles)
        car.setDriver(alice);
        motorcycle.setDriver(alice);
        truck.setDriver(bob);
        tesla.setDriver(bob);

        // 4. Array of the superclass type holds all subclass objects
        Vehicle[] vehicles = {car, motorcycle, truck, tesla};

        // 5. Polymorphic loop: the correct overridden method runs for every element
        System.out.println("=== Vehicle processing ===");
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println();
        }

        // 6. Driver info for each vehicle
        System.out.println("=== Drivers of each vehicle ===");
        for (Vehicle v : vehicles) {
            System.out.print(v.getBrand() + " -> ");
            v.displayDriver();
        }

        // Null-safety demo: a vehicle without a driver does not crash the program
        System.out.println();
        System.out.println("=== Null-safety demo ===");
        Vehicle spare = new Car("Honda", 2015, 2, "Diesel");
        System.out.print(spare.getBrand() + " -> ");
        spare.displayDriver();
    }
}
