
import java.util.Scanner;

class Vehicle {

    String vehicleNumber;
    String vehicleName;
    double rentalPrice;

    Vehicle(String number, String name, double price) {
        vehicleNumber = number;
        vehicleName = name;
        rentalPrice = price;
    }

    double calculateRent(int days) {
        return rentalPrice * days;
    }
}

class Car extends Vehicle {

    Car(String number, String name, double price) {
        super(number, name, price);
    }

    @Override
    double calculateRent(int days) {
        return (rentalPrice + rentalPrice * 0.10) * days;
    }
}

class Bike extends Vehicle {

    Bike(String number, String name, double price) {
        super(number, name, price);
    }

    @Override
    double calculateRent(int days) {
        return (rentalPrice + rentalPrice * 0.05) * days;
    }
}

class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Vehicle Type: ");
        String type = sc.next();

        System.out.print("Enter Vehicle Number: ");
        String number = sc.next();

        System.out.print("Enter Vehicle Name: ");
        String name = sc.next();

        System.out.print("Enter Rental Price Per Day: ");
        double price = sc.nextDouble();

        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        Vehicle v;

        if (type.equalsIgnoreCase("Car")) {
            v = new Car(number, name, price);
        }
        else {
            v = new Bike(number, name, price);
        }

        double total = v.calculateRent(days);

        System.out.println("Vehicle Type: " + type);
        System.out.println("Vehicle Name: " + name);
        System.out.println("Total Rent: " + total);
    }
}

