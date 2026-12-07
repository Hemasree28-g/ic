USE student_db;
SELECT COUNT(*)  FROM students;
SELECT AVG(marks) FROM students;
SELECT MAX(marks) AS highest_marks FROM students;
SELECT MIN(marks) AS lowest_marks FROM students;
SELECT SUM(marks) AS total_marks FROM students;