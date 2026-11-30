CREATE DATABASE college_db;
USE college_db;

CREATE TABLE students (
    student_id INT,
    student_name VARCHAR(100),
    age INT,
    department VARCHAR(50),
    marks DOUBLE
);
INSERT INTO students (student_id, student_name, age, department, marks) VALUES (101, 'Ravi Kumar', 20, 'Computer Science', 85.5);
SELECT *  FROM students WHERE marks > 75;
UPDATE students SET marks = 90.0 WHERE student_id = 101;