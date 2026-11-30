CREATE DATABASE shopping;

USE shopping;

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    price DOUBLE,
    stock_quantity INT
);

INSERT INTO products VALUES
(101, 'Laptop', 55000, 10),
(102, 'Mobile', 25000, 20),
(103, 'Keyboard', 1500, 30),
(104, 'Monitor', 12000, 15),
(105, 'Mouse', 800, 40),
(106, 'Printer', 7500, 12);