public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String id, String brand, double speed, int mileage, boolean hasSidecar) {
        super(id, brand, speed, mileage);
        this.hasSidecar = hasSidecar;
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void move() {
        System.out.println(getBrand() + " motorcycle is moving");
    }

    @Override
    public boolean needsService() {
        return getMileage() >= 6000;
    }

    @Override
    public double rentalPrice(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive");
        }

        double price = 30 * days;
        if (hasSidecar) {
            price += 15 * days;
        }
        return price;
    }

    @Override
    public String toString() {
        return "Motorcycle{" +
                "id='" + getId() + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", speed=" + getSpeed() +
                ", mileage=" + getMileage() +
                ", rented=" + isRented() +
                ", hasSidecar=" + hasSidecar +
                '}';
    }
}
