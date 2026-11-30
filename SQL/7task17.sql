CREATE DATABASE company;

USE company;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE
);

INSERT INTO employees VALUES
(101, 'Arun', 'IT', 45000),
(102, 'Priya', 'HR', 65000),
(103, 'Kumar', 'IT', 55000),
(104, 'Divya', 'Finance', 40000),
(105, 'Rahul', 'Sales', 75000),
(106, 'Sneha', 'HR', 35000);