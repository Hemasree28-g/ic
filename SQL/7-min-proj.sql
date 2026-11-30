CREATE DATABASE IF NOT EXISTS retail_store;
USE retail_store;

CREATE TABLE products (
 product_id INT PRIMARY KEY,
 product_name VARCHAR(100) NOT NULL,
 category VARCHAR(50) NOT NULL,
 price DOUBLE NOT NULL CHECK(price > 0),
 stock_quantity INT NOT NULL DEFAULT 0 CHECK(stock_quantity >= 0),
 supplier VARCHAR(100)
);

CREATE TABLE customers (
 customer_id INT PRIMARY KEY,
 customer_name VARCHAR(100) NOT NULL,
 phone VARCHAR(15) NOT NULL UNIQUE,
 email VARCHAR(100),
 city VARCHAR(50)
);

CREATE TABLE sales (
 sale_id INT PRIMARY KEY,
 customer_id INT NOT NULL,
 sale_date DATE NOT NULL DEFAULT (CURRENT_DATE),
 total_amount DOUBLE NOT NULL CHECK(total_amount >= 0),
 payment_mode VARCHAR(30) NOT NULL,
 CONSTRAINT fk_sales_customer FOREIGN KEY(customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE sale_items (
 sale_item_id INT PRIMARY KEY AUTO_INCREMENT,
 sale_id INT NOT NULL,
 product_id INT NOT NULL,
 quantity INT NOT NULL CHECK(quantity > 0),
 price DOUBLE NOT NULL CHECK(price > 0),
 subtotal DOUBLE NOT NULL CHECK(subtotal >= 0),
 FOREIGN KEY(sale_id) REFERENCES sales(sale_id),
 FOREIGN KEY(product_id) REFERENCES products(product_id)
);

CREATE TABLE stock_history (
 history_id INT PRIMARY KEY AUTO_INCREMENT,
 product_id INT NOT NULL,
 change_type VARCHAR(30) NOT NULL,
 quantity INT NOT NULL,
 change_date DATE NOT NULL DEFAULT (CURRENT_DATE),
 FOREIGN KEY(product_id) REFERENCES products(product_id)
);

INSERT INTO products VALUES
(1,'Laptop','Electronics',55000,12,'Tech Supplier'),
(2,'Smartphone','Electronics',22000,20,'Mobile World'),
(3,'Headphones','Electronics',1500,35,'Sound Hub'),
(4,'Keyboard','Electronics',900,25,'Tech Supplier'),
(5,'Mouse','Electronics',500,40,'Tech Supplier'),
(6,'Rice 5kg','Groceries',450,50,'Fresh Foods'),
(7,'Wheat Flour 5kg','Groceries',280,45,'Fresh Foods'),
(8,'Cooking Oil 1L','Groceries',160,60,'Daily Needs'),
(9,'Sugar 1kg','Groceries',48,70,'Daily Needs'),
(10,'Tea 500g','Groceries',220,30,'Fresh Foods'),
(11,'Chair','Household',1800,14,'Home Store'),
(12,'Table','Household',4200,8,'Home Store'),
(13,'Water Bottle','Household',250,55,'Home Store'),
(14,'Bedsheet','Household',850,18,'Home Store'),
(15,'Towel','Household',300,28,'Home Store'),
(16,'T-Shirt','Clothing',600,32,'Style Suppliers'),
(17,'Jeans','Clothing',1400,22,'Style Suppliers'),
(18,'Jacket','Clothing',2600,9,'Style Suppliers'),
(19,'Shoes','Clothing',2100,16,'Style Suppliers'),
(20,'Socks','Clothing',120,80,'Style Suppliers');

INSERT INTO customers VALUES
(1,'Aarav Sharma','9000000001','aarav@example.com','Delhi'),
(2,'Diya Patel','9000000002','diya@example.com','Mumbai'),
(3,'Kabir Singh','9000000003','kabir@example.com','Delhi'),
(4,'Ananya Rao','9000000004','ananya@example.com','Hyderabad'),
(5,'Ishaan Gupta','9000000005','ishaan@example.com','Pune'),
(6,'Meera Nair','9000000006','meera@example.com','Chennai'),
(7,'Rohan Das','9000000007','rohan@example.com','Kolkata'),
(8,'Sara Khan','9000000008','sara@example.com','Delhi'),
(9,'Arjun Reddy','9000000009','arjun@example.com','Bengaluru'),
(10,'Neha Joshi','9000000010','neha@example.com','Jaipur');
