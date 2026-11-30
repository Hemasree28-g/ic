CREATE DATABASE shopping;

USE shopping;

CREATE TABLE customers (
    customerId INT PRIMARY KEY,
    customerName VARCHAR(100),
    email VARCHAR(100),
    city VARCHAR(50)
);

CREATE TABLE products (
    productId INT PRIMARY KEY,
    productName VARCHAR(100),
    price DOUBLE,
    stock INT
);

CREATE TABLE orders (
    orderId INT PRIMARY KEY,
    customerId INT,
    productId INT,
    quantity INT,
    totalAmount DOUBLE,

    FOREIGN KEY (customerId) REFERENCES customers(customerId),
    FOREIGN KEY (productId) REFERENCES products(productId)
);