class Vehicle {
    void start() {
        System.out.println("Vehicle is starting.");
    }
}

class Car extends Vehicle {
    void display() {
        System.out.println("This is a BMW.");
    }
}

class Bike extends Vehicle {

    void display() {
        System.out.println("This is a R15.");
    }
}

class Truck extends Vehicle {
    void display() {
        System.out.println("This is a Truck.");
    }
}

public class VehicleInheritance {
    public static void main(String[] args) {
        Car c = new Car();
        Bike b = new Bike();
        Truck t = new Truck();
        c.start();
        c.display();
        b.start();
        b.display();
        t.start();
        t.display();
    }
}
