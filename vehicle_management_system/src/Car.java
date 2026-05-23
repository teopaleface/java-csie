import java.util.Objects;

public class Car extends Vehicle {
    private int doors;

    public Car(String id, String brand, double speed, int mileage, int doors) {
        super(id, brand, speed, mileage);
        setDoors(doors);
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        if (doors <= 0) {
            throw new IllegalArgumentException("Doors must be positive");
        }
        this.doors = doors;
    }

    @Override
    public void move() {
        System.out.println(getBrand() + " car is moving");
    }

    @Override
    public boolean needsService() {
        return getMileage() >= 10000;
    }

    @Override
    public double rentalPrice(int days) {
        if (days <= 0) {
            throw new IllegalArgumentException("Days must be positive");
        }

        double price = 50 * days;
        if (doors >= 4) {
            price += price * 0.10;
        }
        return price;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Car)) {
            return false;
        }

        Car car = (Car) o;
        return getId().equals(car.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }

    @Override
    public String toString() {
        return "Car{" +
                "id='" + getId() + '\'' +
                ", brand='" + getBrand() + '\'' +
                ", speed=" + getSpeed() +
                ", mileage=" + getMileage() +
                ", rented=" + isRented() +
                ", doors=" + doors +
                '}';
    }
}
