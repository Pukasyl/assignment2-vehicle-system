public class Main {

    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2018, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 3);
        ElectricCar tesla = new ElectricCar("Tesla", 2023, 4, 75); // bonus: multi-level

        Driver alice = new Driver("Alice Johnson", "KZ-123456");
        Driver bob = new Driver("Bob Smith", "KZ-654321");

        car.setDriver(alice);
        motorcycle.setDriver(alice);
        truck.setDriver(bob);
        tesla.setDriver(bob);

        Vehicle[] vehicles = {car, motorcycle, truck, tesla};

        System.out.println("=== Vehicle processing ===");
        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println();
        }

        System.out.println("=== Drivers of each vehicle ===");
        for (Vehicle v : vehicles) {
            System.out.print(v.getBrand() + " -> ");
            v.displayDriver();
        }

        System.out.println();
        System.out.println("=== Null-safety demo ===");
        Vehicle spare = new Car("Honda", 2015, 2, "Diesel");
        System.out.print(spare.getBrand() + " -> ");
        spare.displayDriver();
    }
}
