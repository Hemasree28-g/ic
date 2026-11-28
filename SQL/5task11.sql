CREATE DATABASE college_db;
USE college_db;
CREATE TABLE student (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50),
    department VARCHAR(30),
    year_of_study INT
);
INSERT INTO student VALUES
(101, 'Arun', 'CSE', 1),
(102, 'Priya', 'ECE', 2),
(103, 'Rahul', 'EEE', 3),
(104, 'Divya', 'CSE', 2),
(105, 'Kiran', 'IT', 1),
(106, 'Sneha', 'ECE', 3),
(107, 'Manoj', 'CSE', 4),
(108, 'Pooja', 'IT', 2),
(109, 'Vijay', 'EEE', 1),
(110, 'Anitha', 'CSE', 3);
