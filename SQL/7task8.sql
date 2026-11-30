CREATE DATABASE company;

USE company;

CREATE TABLE departments (
    departmentId INT PRIMARY KEY,
    departmentName VARCHAR(100)
);

CREATE TABLE employees (
    employeeId INT PRIMARY KEY,
    employeeName VARCHAR(100),
    salary DOUBLE,
    employeeType VARCHAR(50),
    departmentId INT,
    FOREIGN KEY (departmentId) REFERENCES departments(departmentId)
);