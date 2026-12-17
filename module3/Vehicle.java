package module3;

public class Vehicle {
    // Parent class (Superclass)

        int maxSpeed = 120;

        // Parent constructor
        Vehicle(String brand) {
            System.out.println("Vehicle brand: " + brand);
        }

        // Parent method
        void displayInfo() {
            System.out.println("General vehicle information.");
        }
    }

    // Child class (Subclass)
    class Car extends Vehicle {
        int maxSpeed = 180; // Hides parent's maxSpeed

        // Child constructor
        Car(String brand) {
            // 1. Calls the parent class constructor (must be the first line)
            super(brand);
            System.out.println("Car object created.");
        }

        // Overrides parent method
        @Override
        void displayInfo() {
            // 2. Calls the parent class method
            super.displayInfo();
            System.out.println("Specific car information.");
        }

        void showSpeeds() {
            System.out.println("Car max speed: " + maxSpeed);
            // 3. Accesses the hidden parent class variable
            System.out.println("Vehicle max speed: " + super.maxSpeed);
        }
    }

     class scenario {
        public static void main(String[] args) {
            Car myCar = new Car("Toyota");
            System.out.println("---");
            myCar.displayInfo();
            System.out.println("---");
            myCar.showSpeeds();
        }
    }


