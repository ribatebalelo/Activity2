package main;

class Vehicle {

    // Constructor
    Vehicle() {
        System.out.println("Vehicle constructor called");
    }

    // Normal method
    void move() {
        System.out.println("Vehicle is moving");
    }

    // final method
    final void stop() {
        System.out.println("Vehicle stopped");
    }

    // private method (cannot be overridden)
    private void secretMethod() {
        System.out.println("Vehicle's secret");
    }

    // static method
    static void start() {
        System.out.println("Vehicle starting");
    }
}

class Car extends Vehicle {

    // Constructor
    Car() {
        super(); 
        System.out.println("Car constructor called");
    }

    // Overriding move() and calling superclass method
    @Override
    void move() {
        System.out.println("Calling super.move() from Car:");
        super.move(); // Call Vehicle's version
        System.out.println("Car is moving");
    }
    //why private methods cannot be overridden.
    
    // Uncommenting below will cause compile error because stop() is final
    /*
    @Override
    void stop() {
        System.out.println("Car stopped");
    }
    */

    private void secretMethod() {
        System.out.println("Car's secret");
    }

    // Static method hiding
    static void start() {
        System.out.println("Car starting");
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Polymorphism Example ===");
        Vehicle v = new Car();

        System.out.println("\n=== Constructor Order ===");
        Car c1 = new Car(); 

        System.out.println("\n=== super.method() in Override ===");
        c1.move();

        System.out.println("\n=== final Method Attempt (Commented Out) ===");
        

        System.out.println("\n=== private Method Non-Override ===");
       

        System.out.println("\n=== Static Method Hiding ===");
        Vehicle.start(); 
        Car.start();     
        Vehicle v2 = new Car();
        v2.start();     
    }
}

