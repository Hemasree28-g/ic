CREATE DATABASE college;

USE college;

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    student_name VARCHAR(100),
    department VARCHAR(50),
    age INT
);

CREATE TABLE marks (
    mark_id INT PRIMARY KEY,
    student_id INT,
    subject VARCHAR(50),
    marks INT,
    FOREIGN KEY (student_id) REFERENCES students(student_id)
);
INSERT INTO students VALUES
(101, 'Arun', 'CSE', 21),
(102, 'Priya', 'ECE', 22),
(103, 'Kumar', 'IT', 21),
(104, 'Divya', 'CSE', 20),
(105, 'Rahul', 'ECE', 22);

INSERT INTO marks VALUES
(1, 101, 'Java', 90),
(2, 101, 'SQL', 85),
(3, 102, 'Java', 75),
(4, 102, 'SQL', 80),
(5, 103, 'Java', 95),
(6, 103, 'SQL', 88),
(7, 104, 'Java', 70),
(8, 104, 'SQL', 65),
(9, 105, 'Java', 92),
(10, 105, 'SQL', 85);