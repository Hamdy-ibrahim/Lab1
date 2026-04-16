public class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, int speed, double fuelLevel) {
        super(brand, speed, fuelLevel);
    }

    // Overriding
    @Override
    public void accelerate() {
        speed += 15;
        System.out.println("Sedan accelerating to " + speed);
    }

    // Overloading
    public void accelerate(int increase) {
        speed += increase;
        System.out.println("Sedan accelerating by " + increase + " to " + speed);
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Sedan stopped.");
    }

    @Override
    public void gas() {
        fuelLevel += 10;
        System.out.println("Sedan refueled.");
    }

    @Override
    public void startEngine() {
        System.out.println("Sedan engine started.");
    }

    @Override
    public void turnOffEngine() {
        System.out.println("Sedan engine turned off.");
    }
}

