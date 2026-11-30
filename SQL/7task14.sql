CREATE DATABASE customer_db;

USE customer_db;

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    phone_number VARCHAR(15),
    city VARCHAR(50)
);
INSERT INTO customers VALUES
(105, 'Ravi', '9876543210', 'Hyderabad'),
(102, 'Priya', '9876501234', 'Chennai'),
(104, 'Kiran', '9876512345', 'Bangalore'),
(101, 'Sneha', '9876523456', 'Mumbai'),
(103, 'Arun', '9876534567', 'Delhi');