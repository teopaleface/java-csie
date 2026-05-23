public class Truck extends Vehicle {
    private double loadCapacity;

    public Truck(String id, String brand, double speed, int mileage, double loadCapacity) {
        super(id, brand, speed, mileage);
        setLoadCapacity(loadCapacity);
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        if (loadCapacity <= 0) {
            throw new IllegalArgumentException("Load capacity must be positive");
        }
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void move() {
        System.out.println(getBrand() + " truck is moving");
    }

    @Override
    public boolean needsService() {
        return getMileage() >= 15000;
    }

    @Override
    public double rentalPrice(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive");
        }

        return (80 + 0.02 * loadCapacity) * days;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "id='" + getId() + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", speed=" + getSpeed() +
                ", mileage=" + getMileage() +
                ", rented=" + isRented() +
                ", loadCapacity=" + loadCapacity +
                '}';
    }
}
