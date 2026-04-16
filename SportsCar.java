public class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, int speed, double fuelLevel) {
        super(brand, speed, fuelLevel);
    }

    @Override
    public void accelerate() {
        speed += 30;
        System.out.println("SportsCar accelerating to " + speed);
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("SportsCar stopped.");
    }

    @Override
    public void gas() {
        fuelLevel += 15;
        System.out.println("SportsCar refueled.");
    }

    @Override
    public void startEngine() {
        System.out.println("SportsCar engine started.");
    }

    @Override
    public void turnOffEngine() {
        System.out.println("SportsCar engine turned off.");
    }
}

