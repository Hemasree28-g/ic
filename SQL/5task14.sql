CREATE DATABASE company_db;
USE company_db;

CREATE TABLE employee (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(100),
    department VARCHAR(50),
    salary DOUBLE
);
INSERT INTO employee VALUES
(101, 'Arun', 'CSE', 45000),
(102, 'Priya', 'ECE', 50000),
(103, 'Rahul', 'CSE', 60000),
(104, 'Divya', 'HR', 35000),
(105, 'Kiran', 'ECE', 40000),
(106, 'Sneha', 'IT', 55000),
(107, 'Manoj', 'HR', 45000),
(108, 'Pooja', 'IT', 65000),
(109, 'Vijay', 'CSE', 50000),
(110, 'Anitha', 'ECE', 48000);
select*from employee;