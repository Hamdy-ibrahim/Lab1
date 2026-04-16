public abstract class Vehicle {
    protected String brand;
    protected int speed;
    protected double fuelLevel;

    public Vehicle(String brand, int speed, double fuelLevel) {
        this.brand = brand;
        this.speed = speed;
        this.fuelLevel = fuelLevel;
    }

    // Abstract methods
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();
}

