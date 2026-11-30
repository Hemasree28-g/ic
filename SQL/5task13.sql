CREATE DATABASE college_datab;
use college_datab;
CREATE TABLE college_products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    price DOUBLE
);
INSERT INTO college_products VALUES
(1, 'Laptop', 55000),
(2, 'Mobile', 15000),
(3, 'Keyboard', 800),
(4, 'Mouse', 500),
(5, 'Monitor', 12000),
(6, 'Headphones', 2000),
(7, 'Printer', 8500),
(8, 'Tablet', 25000),
(9, 'Speaker', 3000),
(10, 'Smart Watch', 5000);