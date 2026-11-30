create database college_datab;
CREATE TABLE electricity_bills (
    bill_id INT PRIMARY KEY,
    customer_name VARCHAR(100),
    units_consumed INT,
    amount DOUBLE,
    payment_status VARCHAR(20)
);
desc electicity_bills;

