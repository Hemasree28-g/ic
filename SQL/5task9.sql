CREATE DATABASE college_datab;
USE college_datab;
CREATE TABLE customer (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    email VARCHAR(100)
);

CREATE TABLE product(
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    price DOUBLE
);

CREATE TABLE orderss (
    order_id INT PRIMARY KEY,
    customer_id INT,
    product_id INT,
    quantity INT,
    total_amount DOUBLE,
    FOREIGN KEY (customer_id) REFERENCES customer(customer_id),
    FOREIGN KEY (product_id) REFERENCES product(product_id)
);

INSERT INTO customer VALUES
(101, 'Ravi', 'ravi@gmail.com'),
(102, 'Priya', 'priya@gmail.com'),
(103, 'Arun', 'arun@gmail.com'),
(104, 'Sneha', 'sneha@gmail.com'),
(105, 'Kiran', 'kiran@gmail.com');

INSERT INTO product VALUES
(1, 'Laptop', 50000),
(2, 'Mobile', 20000),
(3, 'Keyboard', 1500),
(4, 'Mouse', 800),
(5, 'Headphones', 2500);

INSERT INTO orderss VALUES
(1001, 101, 1, 1, 50000),
(1002, 102, 2, 2, 40000),
(1003, 103, 3, 3, 4500),
(1004, 101, 4, 2, 1600),
(1005, 104, 5, 1, 2500),
(1006, 102, 1, 1, 50000),
(1007, 103, 2, 1, 20000),
(1008, 104, 3, 2, 3000);
