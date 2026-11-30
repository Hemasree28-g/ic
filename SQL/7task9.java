CREATE DATABASE examination;

USE examination;

CREATE TABLE exam_results (
    resultId INT PRIMARY KEY,
    studentId INT,
    studentName VARCHAR(100),
    subject VARCHAR(50),
    marks INT,
    result VARCHAR(20)
);