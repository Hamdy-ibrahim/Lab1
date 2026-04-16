public class Bus extends Vehicle {

    public Bus(String brand, int speed, double fuelLevel) {
        super(brand, speed, fuelLevel);
    }

    @Override
    public void accelerate() {
        speed += 5;
        System.out.println("Bus accelerating to " + speed);
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Bus stopped.");
    }

    @Override
    public void gas() {
        fuelLevel += 20;
        System.out.println("Bus refueled.");
    }
}

