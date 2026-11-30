CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE
);
INSERT INTO employees VALUES
(101, 'Ravi', 'IT', 45000),
(102, 'Priya', 'HR', 50000),
(103, 'Kiran', 'IT', 55000),
(104, 'Sneha', 'Finance', 60000),
(105, 'Arun', 'HR', 40000);