class Vehicle {
    String brand = "Honda";
    int speed = 100;
    void start() {
        System.out.println("Vehicle is Starting");
    }
}
class Car extends Vehicle {
    void carDetails() {
        System.out.println("Car Brand: " + brand);
        System.out.println("Car Speed: " + speed + " km/hr");
    }
}
class Bike extends Vehicle {
    void bikeDetails() {
        System.out.println("Bike Brand: " + brand);
        System.out.println("Bike Speed: " + speed + " km/hr");
    }
}
public class Motor2 {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.carDetails();
        System.out.println();
        Bike b = new Bike();
        b.start();
        b.bikeDetails();
    }
}