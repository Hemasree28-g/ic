CREATE DATABASE college;

USE college;

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    department VARCHAR(50)
);

INSERT INTO students VALUES
(101, 'Arun', 'CSE'),
(102, 'Priya', 'ECE'),
(103, 'Kumar', 'IT'),
(104, 'Arun', 'CSE'),
(105, 'Divya', 'CSE'),
(106, 'Priya', 'ECE');