public class Demo {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Car("C1", "Dacia", 180, 9000, 4);
        vehicles[1] = new Motorcycle("M1", "Yamaha", 220, 6500, false);
        vehicles[2] = new Truck("T1", "Volvo", 140, 16000, 12000);

        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].move();
        }

        Car car1 = new Car("C2", "BMW", 240, 3000, 2);
        Car car2 = new Car("C2", "BMW", 240, 3000, 2);
        System.out.println("car1 equals car2: " + car1.equals(car2));

        Garage garage = new Garage(10);
        garage.add(new Car("C3", "Toyota", 190, 12000, 4));
        garage.add(new Car("C4", "Ford", 200, 4000, 2));
        garage.add(new Motorcycle("M2", "Honda", 210, 2000, true));
        garage.add(new Truck("T2", "Mercedes", 130, 18000, 9000));
        garage.add(new Truck("T3", "MAN", 125, 7000, 15000));

        garage.rentById("C4");
        garage.rentById("M2");

        garage.printAvailable();
        garage.printNeedsService();
        garage.printRentalEstimate("C3", 3);
        garage.printRentalEstimate("M2", 2);
        garage.printRentalEstimate("T2", 5);

        garage.returnById("C4", 250);
        garage.printAvailable();
    }
}
