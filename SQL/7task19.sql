CREATE DATABASE shopping;

USE shopping;

CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    product_name VARCHAR(100),
    total_amount DOUBLE,
    order_status VARCHAR(30)
);

INSERT INTO orders VALUES
(101, 'Arun', 'Laptop', 55000, 'Pending'),
(102, 'Priya', 'Mobile', 25000, 'Completed'),
(103, 'Kumar', 'Keyboard', 1500, 'Pending'),
(104, 'Divya', 'Monitor', 12000, 'Pending'),
(105, 'Rahul', 'Mouse', 800, 'Completed'),
(106, 'Sneha', 'Printer', 7500, 'Pending');