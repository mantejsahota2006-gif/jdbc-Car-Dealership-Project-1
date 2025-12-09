package com.pluralsight;

import java.time.LocalDate;

public class LeaseContract {
    private int id;
    private int vehicleId;
    private double monthlyPayment;
    private int termMonths;
    private String customerName;
    private LocalDate date;

    public LeaseContract(int vehicleId, double monthlyPayment, int termMonths, String customerName) {
        this.vehicleId = vehicleId;
        this.monthlyPayment = monthlyPayment;
        this.termMonths = termMonths;
        this.customerName = customerName;
        this.date = LocalDate.now();
    }
}
