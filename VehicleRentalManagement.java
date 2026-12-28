import java.util.Scanner;

class Vehicle {
    protected String vehicleNumber;
    protected String vehicleName;
    protected double rentalPricePerDay;

    public Vehicle(String vehicleNumber, String vehicleName, double rentalPricePerDay) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleName = vehicleName;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    public double calculateRent(int days) {
        return rentalPricePerDay * days;
    }
}

class Car extends Vehicle {
    public Car(String vehicleNumber, String vehicleName, double rentalPricePerDay) {
        super(vehicleNumber, vehicleName, rentalPricePerDay);
    }

    @Override
    public double calculateRent(int days) {
        double perDayWithCharge = rentalPricePerDay * 1.10;
        return perDayWithCharge * days;
    }
}

class Bike extends Vehicle {
    public Bike(String vehicleNumber, String vehicleName, double rentalPricePerDay) {
        super(vehicleNumber, vehicleName, rentalPricePerDay);
    }

    @Override
    public double calculateRent(int days) {
        double perDayWithCharge = rentalPricePerDay * 1.05;
        return perDayWithCharge * days;
    }
}

public class VehicleRentalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.nextLine().trim();
        String number = sc.nextLine().trim();
        String name = sc.nextLine().trim();
        double price = sc.nextDouble();
        int days = sc.nextInt();

        Vehicle vehicle = type.equalsIgnoreCase("Car")
                ? new Car(number, name, price)
                : new Bike(number, name, price);

        System.out.println("Vehicle Type: " + type);
        System.out.println("Vehicle Name: " + name);
        System.out.println("Total Rent: " + vehicle.calculateRent(days));
        sc.close();
    }
}
