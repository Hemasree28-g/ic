CREATE DATABASE company;

USE company;

CREATE TABLE employees (
    employeeId INT PRIMARY KEY,
    employeeName VARCHAR(100),
    designation VARCHAR(50),
    salary DOUBLE,
    department VARCHAR(50)
);