CREATE DATABASE hospital;

USE hospital;

CREATE TABLE patients (
    patientId INT PRIMARY KEY,
    patientName VARCHAR(100),
    age INT,
    disease VARCHAR(100),
    doctorName VARCHAR(100),
    consultationFee DOUBLE
);