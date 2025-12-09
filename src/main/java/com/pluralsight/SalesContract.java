package com.pluralsight;

import java.time.LocalDate;

public class SalesContract {
    private int id;
    private int vehicleId;
    private double salesPrice;
    private String customerName;
    private LocalDate date;

    public SalesContract(int vehicleId, double salesPrice, String customerName) {
        this.vehicleId = vehicleId;
        this.salesPrice = salesPrice;
        this.customerName = customerName;
        this.date = LocalDate.now();
    }
}