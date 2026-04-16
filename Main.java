public class Main {
    public static void main(String[] args) {

        Sedan sedan = new Sedan("Toyota", 0, 50);

        // Interface methods
        sedan.startEngine();

        // Overriding
        sedan.accelerate();

        // Overloading
        sedan.accelerate(20);

        sedan.gas();
        sedan.stop();

        sedan.turnOffEngine();
    }
}

