CREATE DATABASE scholarship_management;

USE scholarship_management;

CREATE TABLE scholarships (
    scholarship_id BIGINT PRIMARY KEY AUTO_INCREMENT,
    scholarship_name VARCHAR(150),
    scholarship_type VARCHAR(100),
    eligible_course VARCHAR(100),
    minimum_percentage DOUBLE,
    scholarship_amount DOUBLE,
    application_deadline DATE,
    scholarship_status VARCHAR(50)
);