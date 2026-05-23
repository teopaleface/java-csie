public abstract class Vehicle {
    private String id;
    private String brand;
    private double speed;
    private int mileage;
    private boolean rented;

    public Vehicle(String id, String brand, double speed, int mileage) {
        setId(id);
        setBrand(brand);
        setSpeed(speed);
        setMileage(mileage);
        this.rented = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id cannot be empty");
        }
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        this.brand = brand;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        if (speed < 0) {
            throw new IllegalArgumentException("Speed cannot be negative");
        }
        this.speed = speed;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        if (mileage < 0) {
            throw new IllegalArgumentException("Mileage cannot be negative");
        }
        this.mileage = mileage;
    }

    public boolean isRented() {
        return rented;
    }

    public void rent() {
        if (rented) {
            throw new IllegalStateException("Vehicle is already rented");
        }
        rented = true;
    }

    public void returnVehicle(int drivenKm) {
        if (!rented) {
            throw new IllegalStateException("Vehicle is not rented");
        }

        if (drivenKm <= 0) {
            throw new IllegalArgumentException("Driven kilometers must be positive");
        }

        mileage += drivenKm;
        rented = false;
    }

    public abstract void move();

    public abstract boolean needsService();

    public abstract double rentalPrice(int days);

    @Override
    public String toString() {
        return "Vehicle{" +
                "id='" + id + '\'' +
                ", brand='" + brand + '\'' +
                ", speed=" + speed +
                ", mileage=" + mileage +
                ", rented=" + rented +
                '}';
    }
}
