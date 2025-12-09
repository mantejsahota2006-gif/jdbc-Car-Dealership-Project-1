CREATE DATABASE IF NOT EXISTS dealership;
USE dealership;

CREATE TABLE vehicles (
    vehicle_id INT AUTO_INCREMENT PRIMARY KEY,
    make VARCHAR(50),
    model VARCHAR(50),
    year INT,
    price DECIMAL(10,2),
    color VARCHAR(40),
    mileage INT,
    sold BOOLEAN DEFAULT FALSE
);

CREATE TABLE sales_contracts (
    contract_id INT AUTO_INCREMENT PRIMARY KEY,
    vehicle_id INT,
    sales_price DECIMAL(10,2),
    customer_name VARCHAR(100),
    date DATE,
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id)
);

CREATE TABLE lease_contracts (
    contract_id INT AUTO_INCREMENT PRIMARY KEY,
    vehicle_id INT,
    monthly_payment DECIMAL(10,2),
    term_months INT,
    customer_name VARCHAR(100),
    date DATE,
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(vehicle_id)
);