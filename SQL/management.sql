CREATE DATABASE coupon_management;
USE coupon_management;
CREATE TABLE coupons (
    coupon_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    coupon_code VARCHAR(100) UNIQUE,
    description VARCHAR(255),
    discount_percentage DOUBLE,
    minimum_order_amount DOUBLE,
    expiry_date DATE,
    is_active BOOLEAN
);