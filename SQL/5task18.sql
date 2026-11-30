use college_datab;
CREATE TABLE sales (
    sale_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    quantity INT,
    amount DOUBLE,
    sale_date DATE
);
INSERT INTO sales VALUES
(1, 'Laptop', 2, 50000, '2026-11-01'),
(2, 'Mobile', 3, 30000, '2026-11-02'),
(3, 'Keyboard', 5, 2500, '2026-11-03'),
(4, 'Mouse', 4, 2000, '2026-11-04'),
(5, 'Monitor', 2, 24000, '2026-11-05'),
(6, 'Headphones', 3, 6000, '2026-11-06'),
(7, 'Printer', 1, 8500, '2026-11-07'),
(8, 'Tablet', 2, 40000, '2026-11-08'),
(9, 'Speaker', 4, 12000, '2026-11-09'),
(10, 'Smart Watch', 2, 10000, '2026-11-10'),
(11, 'Laptop', 1, 55000, '2026-11-11'),
(12, 'Mobile', 2, 20000, '2026-11-12'),
(13, 'Keyboard', 3, 1500, '2026-11-13'),
(14, 'Monitor', 1, 12000, '2026-11-14'),
(15, 'Printer', 2, 17000, '2026-11-15');