USE inventory_datab;
select * from products;
select * from products where costing >1000;
SELECT * FROM products WHERE product_name LIKE '%Phone%';
SELECT * FROM products WHERE category = 'Electronics'OR category = 'Furniture';
SELECT * FROM products WHERE category IN ('Electronics', 'Furniture');