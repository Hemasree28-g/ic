CREATE DATABASE company_db;
USE company_db;

CREATE TABLE employees (
    employee_id INT,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    department VARCHAR(50),
    salary DOUBLE
);
INSERT INTO employees
(employee_id, employee_name, designation, department, salary)
VALUES
(101, 'Ramesh Kumar', 'Software Engineer', 'IT', 45000);