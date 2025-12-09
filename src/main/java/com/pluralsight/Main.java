package com.dealership;

import com.dealership.dao.VehicleDao;
import com.dealership.models.Vehicle;

import java.io.FileInputStream;
import java.util.List;
import java.util.Properties;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Properties props = new Properties();
        props.load(new FileInputStream("src/main/resources/application.properties"));

        VehicleDao vehicleDao = new VehicleDao(props);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== CAR DEALERSHIP ===");
            System.out.println("1. List Vehicles");
            System.out.println("2. Add Vehicle");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> listVehicles(vehicleDao);
                case 2 -> addVehicle(vehicleDao, scanner);
                case 0 -> System.exit(0);
            }
        }
    }

    private static void listVehicles(VehicleDao dao) {
        List<Vehicle> list = dao.getAll();
        list.forEach(System.out::println);
    }

    private static void addVehicle(VehicleDao dao, Scanner sc) {
        System.out.print("Make: ");
        String make = sc.nextLine();
        System.out.print("Model: ");
        String model = sc.nextLine();
        System.out.print("Year: ");
        int year = Integer.parseInt(sc.nextLine());
        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Color: ");
        String color = sc.nextLine();
        System.out.print("Mileage: ");
        int mileage = Integer.parseInt(sc.nextLine());

        Vehicle v = new Vehicle(make, model, year, price, color, mileage);

        dao.add(v);
        System.out.println("Vehicle added!");
    }
}