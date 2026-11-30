use college_datab;
CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(15)
);
INSERT INTO customers VALUES
(1, 'Hema', 'hema@gmail.com', '9876543210'),
(2, 'Ravi', 'ravi@gmail.com', '9876543211'),
(3, 'Sneha', 'sneha@gmail.com', '9876543212'),
(4, 'Priya', 'priya@gmail.com', '9876543213'),
(5, 'Rahul', 'rahul@gmail.com', '9876543214'),
(6, 'Anjali', 'anjali@gmail.com', '9876543215'),
(7, 'Kiran', 'kiran@gmail.com', '9876543216'),
(8, 'Arjun', 'arjun@gmail.com', '9876543217'),
(9, 'Divya', 'divya@gmail.com', '9876543218'),
(10, 'Manoj', 'manoj@gmail.com', '9876543219');