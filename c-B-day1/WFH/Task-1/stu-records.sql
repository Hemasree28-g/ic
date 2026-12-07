USE student_db;

UPDATE students SET marks = 95 WHERE student_id = 1;
UPDATE students SET department = 'IT' WHERE student_id = 2;
DELETE FROM students WHERE student_id = 3;
UPDATE students SET marks = marks + 5;