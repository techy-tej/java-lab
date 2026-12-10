// Q1: Vehicle -> Car -> ElectricCar with interface Chargeable
interface Chargeable {
    void charge();
}

class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
        System.out.println("Vehicle constructor");
    }

    void display() {
        System.out.println("Vehicle brand: " + brand);
    }
}

class Car extends Vehicle {
    int seats;

    Car(String brand, int seats) {
        super(brand);                       // calls Vehicle constructor
        this.seats = seats;
        System.out.println("Car constructor");
    }

    @Override
    void display() {
        super.display();                    // calls Vehicle.display()
        System.out.println("Car seats: " + seats);
    }
}

class ElectricCar extends Car implements Chargeable {
    int battery;

    ElectricCar(String brand, int seats, int battery) {
        super(brand, seats);                // calls Car constructor
        this.battery = battery;
        System.out.println("ElectricCar constructor");
    }

    @Override
    void display() {
        super.display();                    // calls Car.display()
        System.out.println("Battery: " + battery + " kWh");
    }

    @Override
    public void charge() {
        System.out.println("Charging the electric car...");
    }
}

public class Q1 {
    public static void main(String[] args) {
        // Order of constructors: Vehicle -> Car -> ElectricCar
        Vehicle v = new ElectricCar("Tesla", 5, 75);

        // Runtime polymorphism: the ElectricCar version of display() runs
        v.display();

        // Chargeable reference to the same object
        Chargeable c = (Chargeable) v;
        c.charge();

        // Same Vehicle reference type, different object -> different display()
        System.out.println("---- Now a normal Car ----");
        v = new Car("Honda", 4);
        v.display();
    }
}
