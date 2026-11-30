CREATE DATABASE vehicle_rental;

USE vehicle_rental;

CREATE TABLE vehicles (
    vehicleId INT PRIMARY KEY,
    vehicleName VARCHAR(100),
    vehicleType VARCHAR(50),
    rentPerDay DOUBLE,
    availability VARCHAR(20)
);