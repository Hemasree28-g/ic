CREATE DATABASE product_db;

USE product_db;

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DOUBLE
);
INSERT INTO products VALUES
(101, 'Laptop', 'Electronics', 55000),
(102, 'Mobile', 'Electronics', 25000),
(103, 'Shirt', 'Clothing', 1500),
(104, 'Jeans', 'Clothing', 2000),
(105, 'Book', 'Books', 500),
(106, 'Headphones', 'Electronics', 3000),
(107, 'Notebook', 'Books', 100);