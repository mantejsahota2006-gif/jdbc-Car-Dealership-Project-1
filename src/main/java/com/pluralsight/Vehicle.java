package com.pluralsight;

public class Vehicle {
    private int id;
    private String make;
    private String model;
    private int year;
    private double price;
    private String color;
    private int mileage;
    private boolean sold;

    public Vehicle(int id, String make, String model, int year, double price, String color, int mileage, boolean sold) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
        this.color = color;
        this.mileage = mileage;
        this.sold = sold;
    }

    public Vehicle(String make, String model, int year, double price, String color, int mileage) {
        this(0, make, model, year, price, color, mileage, false);
    }

    // getters + setters + toString
}
