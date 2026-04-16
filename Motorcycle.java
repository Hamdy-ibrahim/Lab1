public class Motorcycle extends Vehicle {

    public Motorcycle(String brand, int speed, double fuelLevel) {
        super(brand, speed, fuelLevel);
    }

    @Override
    public void accelerate() {
        speed += 10;
        System.out.println("Motorcycle accelerating to " + speed);
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Motorcycle stopped.");
    }

    @Override
    public void gas() {
        fuelLevel += 5;
        System.out.println("Motorcycle refueled.");
    }
}

