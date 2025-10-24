import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main application class for the Vehicle Rental System.
 * Contains all necessary classes, interfaces, and the main execution logic.
 * This class also includes helper methods for robust user input.
 */
public class VehicleRentalSystem {

    // --- ENUMS for Type Safety and Readability (Best Practice) ---

    /** Enumeration for the various types of fuel a vehicle can use. */
    public enum FuelType { PETROL, DIESEL, ELECTRIC, UNKNOWN }

    /** Enumeration for different motorcycle styles. */
    public enum MotorcycleType { SPORT, CRUISER, OFF_ROAD, UNKNOWN }

    /** Enumeration for the transmission types available in trucks. */
    public enum TransmissionType { MANUAL, AUTOMATIC }

    // --- INTERFACE DEFINITIONS (The Core Contract) ---

    /**
     * Interface defining the essential details common to all vehicles.
     * This forms the primary contract for the rental system.
     */
    public interface Vehicle {
        String getMake();
        String getModel();
        int getYear();
        String displayDetails(); // Common method to summarize the vehicle
    }

    /**
     * Interface defining additional attributes specific to Car vehicles.
     */
    public interface CarVehicle {
        void setNumDoors(int numDoors);
        int getNumDoors();
        void setFuelType(FuelType fuelType);
        FuelType getFuelType();
    }

    /**
     * Interface defining additional attributes specific to Motorcycle vehicles.
     */
    public interface MotorVehicle {
        void setNumWheels(int numWheels);
        int getNumWheels();
        void setMotorcycleType(MotorcycleType type);
        MotorcycleType getMotorcycleType();
    }

    /**
     * Interface defining additional attributes specific to Truck vehicles.
     */
    public interface TruckVehicle {
        void setCargoCapacity(double capacityTons);
        double getCargoCapacity();
        void setTransmissionType(TransmissionType type);
        TransmissionType getTransmissionType();
    }

    // --- CLASS IMPLEMENTATIONS ---

    /**
     * Represents a Car in the rental system.
     * Implements both the basic Vehicle contract and Car-specific details.
     */
    public static class Car implements Vehicle, CarVehicle {
        private String make;
        private String model;
        private int year;
        private int numDoors;
        private FuelType fuelType;

        public Car(String make, String model, int year) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.fuelType = FuelType.UNKNOWN; // Initialize default
        }

        // Implementation of Vehicle interface methods
        @Override
        public String getMake() { return make; }
        @Override
        public String getModel() { return model; }
        @Override
        public int getYear() { return year; }

        // Implementation of CarVehicle interface methods
        @Override
        public void setNumDoors(int numDoors) { this.numDoors = numDoors; }
        @Override
        public int getNumDoors() { return numDoors; }
        @Override
        public void setFuelType(FuelType fuelType) { this.fuelType = fuelType; }
        @Override
        public FuelType getFuelType() { return fuelType; }

        /**
         * Generates a detailed string representation of the Car object.
         * @return A formatted string with all car details.
         */
        @Override
        public String displayDetails() {
            return String.format("Type: Car\n  Make/Model/Year: %s %s (%d)\n  Doors: %d\n  Fuel Type: %s",
                    make, model, year, numDoors, fuelType.name());
        }
    }

    /**
     * Represents a Motorcycle in the rental system.
     * Implements both the basic Vehicle contract and Motorcycle-specific details.
     */
    public static class Motorcycle implements Vehicle, MotorVehicle {
        private String make;
        private String model;
        private int year;
        private int numWheels;
        private MotorcycleType type;

        public Motorcycle(String make, String model, int year) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.numWheels = 2; // Default for motorcycle
            this.type = MotorcycleType.UNKNOWN; // Initialize default
        }

        // Implementation of Vehicle interface methods
        @Override
        public String getMake() { return make; }
        @Override
        public String getModel() { return model; }
        @Override
        public int getYear() { return year; }

        // Implementation of MotorVehicle interface methods
        @Override
        public void setNumWheels(int numWheels) { this.numWheels = numWheels; }
        @Override
        public int getNumWheels() { return numWheels; }
        @Override
        public void setMotorcycleType(MotorcycleType type) { this.type = type; }
        @Override
        public MotorcycleType getMotorcycleType() { return type; }

        /**
         * Generates a detailed string representation of the Motorcycle object.
         * @return A formatted string with all motorcycle details.
         */
        @Override
        public String displayDetails() {
            return String.format("Type: Motorcycle\n  Make/Model/Year: %s %s (%d)\n  Wheels: %d\n  Style: %s",
                    make, model, year, numWheels, type.name());
        }
    }

    /**
     * Represents a Truck in the rental system.
     * Implements both the basic Vehicle contract and Truck-specific details.
     */
    public static class Truck implements Vehicle, TruckVehicle {
        private String make;
        private String model;
        private int year;
        private double cargoCapacityTons;
        private TransmissionType transmissionType;

        public Truck(String make, String model, int year) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.cargoCapacityTons = 0.0;
            this.transmissionType = TransmissionType.MANUAL; // Initialize default
        }

        // Implementation of Vehicle interface methods
        @Override
        public String getMake() { return make; }
        @Override
        public String getModel() { return model; }
        @Override
        public int getYear() { return year; }

        // Implementation of TruckVehicle interface methods
        @Override
        public void setCargoCapacity(double capacityTons) { this.cargoCapacityTons = capacityTons; }
        @Override
        public double getCargoCapacity() { return cargoCapacityTons; }
        @Override
        public void setTransmissionType(TransmissionType type) { this.transmissionType = type; }
        @Override
        public TransmissionType getTransmissionType() { return transmissionType; }

        /**
         * Generates a detailed string representation of the Truck object.
         * @return A formatted string with all truck details.
         */
        @Override
        public String displayDetails() {
            return String.format("Type: Truck\n  Make/Model/Year: %s %s (%d)\n  Capacity: %.1f tons\n  Transmission: %s",
                    make, model, year, cargoCapacityTons, transmissionType.name());
        }
    }

    // --- MAIN PROGRAM LOGIC AND INPUT HANDLERS ---

    private static Scanner scanner = new Scanner(System.in);
    private static List<Vehicle> rentalFleet = new ArrayList<>();

    /**
     * Helper method to read a valid integer from the user, with robust error handling.
     * Addresses the Error Handling requirement.
     * @param prompt The message to display to the user.
     * @return A valid integer provided by the user.
     */
    private static int getIntInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                return input;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine(); // Clear the invalid input from the buffer
            }
        }
    }

    /**
     * Helper method to read a valid double from the user, with robust error handling.
     * @param prompt The message to display to the user.
     * @return A valid double provided by the user.
     */
    private static double getDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double input = scanner.nextDouble();
                scanner.nextLine(); // Consume newline
                return input;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (e.g., 5.5).");
                scanner.nextLine(); // Clear the invalid input from the buffer
            }
        }
    }

    /**
     * Allows the user to create and configure a new Car object.
     */
    private static void createCar() {
        System.out.println("\n--- New Car Entry ---");
        System.out.print("Enter Car Make: ");
        String make = scanner.nextLine();
        System.out.print("Enter Car Model: ");
        String model = scanner.nextLine();
        int year = getIntInput("Enter Manufacturing Year: ");

        Car car = new Car(make, model, year);

        // CarVehicle specific inputs
        int doors = getIntInput("Enter Number of Doors (2 or 4): ");
        car.setNumDoors(doors);

        System.out.print("Enter Fuel Type (PETROL/DIESEL/ELECTRIC): ");
        String fuelInput = scanner.nextLine().toUpperCase();
        try {
            car.setFuelType(FuelType.valueOf(fuelInput));
        } catch (IllegalArgumentException e) {
            System.out.println("Warning: Invalid fuel type entered. Setting to UNKNOWN.");
            car.setFuelType(FuelType.UNKNOWN);
        }

        rentalFleet.add(car);
        System.out.println("Car added successfully!");
    }

    /**
     * Allows the user to create and configure a new Motorcycle object.
     */
    private static void createMotorcycle() {
        System.out.println("\n--- New Motorcycle Entry ---");
        System.out.print("Enter Motorcycle Make: ");
        String make = scanner.nextLine();
        System.out.print("Enter Motorcycle Model: ");
        String model = scanner.nextLine();
        int year = getIntInput("Enter Manufacturing Year: ");

        Motorcycle bike = new Motorcycle(make, model, year);

        // MotorVehicle specific inputs
        int wheels = getIntInput("Enter Number of Wheels (usually 2): ");
        bike.setNumWheels(wheels);

        System.out.print("Enter Bike Type (SPORT/CRUISER/OFF_ROAD): ");
        String typeInput = scanner.nextLine().toUpperCase();
        try {
            bike.setMotorcycleType(MotorcycleType.valueOf(typeInput));
        } catch (IllegalArgumentException e) {
            System.out.println("Warning: Invalid bike type entered. Setting to UNKNOWN.");
            bike.setMotorcycleType(MotorcycleType.UNKNOWN);
        }

        rentalFleet.add(bike);
        System.out.println("Motorcycle added successfully!");
    }

    /**
     * Allows the user to create and configure a new Truck object.
     */
    private static void createTruck() {
        System.out.println("\n--- New Truck Entry ---");
        System.out.print("Enter Truck Make: ");
        String make = scanner.nextLine();
        System.out.print("Enter Truck Model: ");
        String model = scanner.nextLine();
        int year = getIntInput("Enter Manufacturing Year: ");

        Truck truck = new Truck(make, model, year);

        // TruckVehicle specific inputs
        double capacity = getDoubleInput("Enter Cargo Capacity (in tons, e.g., 5.0): ");
        truck.setCargoCapacity(capacity);

        System.out.print("Enter Transmission Type (MANUAL/AUTOMATIC): ");
        String transInput = scanner.nextLine().toUpperCase();
        try {
            truck.setTransmissionType(TransmissionType.valueOf(transInput));
        } catch (IllegalArgumentException e) {
            System.out.println("Warning: Invalid transmission type entered. Setting to MANUAL.");
            truck.setTransmissionType(TransmissionType.MANUAL);
        }

        rentalFleet.add(truck);
        System.out.println("Truck added successfully!");
    }

    /**
     * Displays all vehicles currently in the rental fleet.
     * Demonstrates polymorphism by calling displayDetails() on the Vehicle interface type.
     */
    private static void displayFleet() {
        System.out.println("\n==================================");
        System.out.println("        CURRENT RENTAL FLEET");
        System.out.println("==================================");

        if (rentalFleet.isEmpty()) {
            System.out.println("The fleet is currently empty. Add some vehicles!");
            return;
        }

        for (int i = 0; i < rentalFleet.size(); i++) {
            Vehicle vehicle = rentalFleet.get(i);
            System.out.printf("--- Vehicle #%d ---\n", i + 1);
            System.out.println(vehicle.displayDetails());
        }
        System.out.println("==================================\n");
    }

    /**
     * The entry point of the application. Handles the main menu loop.
     */
    public static void main(String[] args) {
        System.out.println("Welcome to the Car Rental Agency Vehicle Management System.");

        // Initializing Scanner only once
        boolean running = true;

        while (running) {
            System.out.println("\nChoose an action:");
            System.out.println("1. Add a Car");
            System.out.println("2. Add a Motorcycle");
            System.out.println("3. Add a Truck");
            System.out.println("4. View All Vehicles in Fleet");
            System.out.println("5. Exit System");

            int choice = getIntInput("Enter choice (1-5): ");

            switch (choice) {
                case 1:
                    createCar();
                    break;
                case 2:
                    createMotorcycle();
                    break;
                case 3:
                    createTruck();
                    break;
                case 4:
                    displayFleet();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using the Vehicle Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 5.");
            }
        }
        scanner.close();
    }
}
