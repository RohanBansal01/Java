class User {
    public static String name;
    public static int age;
    public static String phoneNumber;
    public static String email;
    public static String paymentMethod;

    public static void setUser(String name, int age, String phoneNumber, String email, String paymentMethod) {
        User.name = name;
        User.age = age;
        User.phoneNumber = phoneNumber;
        User.email = email;
        User.paymentMethod = paymentMethod;
    }
}

class Vehicle {
    public static String vehicleNumber;
    public static String model;
    public static String color;
    public static int capacity;
    public static String type;

    public static void setVehicle(String vehicleNumber, String model, String color, int capacity, String type) {
        Vehicle.vehicleNumber = vehicleNumber;
        Vehicle.model = model;
        Vehicle.color = color;
        Vehicle.capacity = capacity;
        Vehicle.type = type;
    }
}

class Driver {
    public static String name;
    public static int experience;
    public static String licenseNumber;
    public static String phoneNumber;
    public static double rating;

    public static void setDriver(String name, int experience, String licenseNumber, String phoneNumber, double rating) {
        Driver.name = name;
        Driver.experience = experience;
        Driver.licenseNumber = licenseNumber;
        Driver.phoneNumber = phoneNumber;
        Driver.rating = rating;
    }
}

class Location {
    public static String pickup;
    public static String destination;
    public static double distance;
    public static String city;
    public static String landmark;

    public static void setLocation(String pickup, String destination, double distance, String city, String landmark) {
        Location.pickup = pickup;
        Location.destination = destination;
        Location.distance = distance;
        Location.city = city;
        Location.landmark = landmark;
    }
}

class Ola {
    public static double fare;

    public static void setOlaRide(double fare) {
        Ola.fare = fare;
    }

    public static void printRideDetails() {
        System.out.println("Ola Ride Details:");
        System.out.println("User: " + User.name);
        System.out.println("Vehicle: " + Vehicle.model + " - " + Vehicle.color);
        System.out.println("Driver: " + Driver.name + " (Rating: " + Driver.rating + ")");
        System.out.println("Pickup: " + Location.pickup);
        System.out.println("Destination: " + Location.destination);
        System.out.println("Fare: Rs. " + fare);
    }
}

public class Main {
    public static void main(String[] args) {
        
        User.setUser("Alice", 25, "9876543210", "alice@example.com", "Credit Card");
        Vehicle.setVehicle("MH12AB1234", "Toyota", "Black", 4, "Car");
        Driver.setDriver("John Doe", 5, "DL12345678", "9876543210", 4.8);
        Location.setLocation("MG Road", "Airport", 12.5, "Bangalore", "Near Metro Station");
        Ola.setOlaRide(350.0);
        
        
        Ola.printRideDetails();
    }
}
