CREATE DATABASE inventory_datab;

USE inventory_datab;
CREATE TABLE products (
    product_id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DECIMAL(10,2),
    quantity INT,
    supplier VARCHAR(100)
);
INSERT INTO products VALUES
('Laptop', 'Electronics', 55000.00, 10, 'Dell Suppliers'),
('Mobile Phone', 'Electronics', 25000.00, 20, 'Samsung Traders'),
('Keyboard', 'Accessories', 1200.00, 50, 'HP Suppliers'),
('Mouse', 'Accessories', 600.00, 40, 'Logitech Traders'),
('Office Chair', 'Furniture', 7500.00, 15, 'Furniture World'),
('Office Table', 'Furniture', 12000.00, 10, 'Wooden House'),
('Headphones', 'Electronics', 1800.00, 30, 'Sony Suppliers'),
('Printer', 'Electronics', 15000.00, 8, 'Canon Traders'),
('Notebook', 'Stationery', 80.00, 100, 'Classmate Suppliers'),
('Pen', 'Stationery', 20.00, 200, 'Cello Traders');
select * from products;