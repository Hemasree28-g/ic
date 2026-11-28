CREATE DATABASE shopping_db;
USE shopping_db;
CREATE TABLE orders (
    order_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    product_name VARCHAR(100),
    quantity INT,
    total_amount DOUBLE,
    order_status VARCHAR(30)
);