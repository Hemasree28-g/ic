CREATE DATABASE library;

USE library;

CREATE TABLE books (
    book_id INT PRIMARY KEY,
    book_name VARCHAR(100),
    author VARCHAR(100),
    category VARCHAR(50),
    available_copies INT
);

INSERT INTO books VALUES
(101, 'Java Programming', 'James Gosling', 'Programming', 10),
(102, 'Python Basics', 'Guido van Rossum', 'Programming', 15),
(103, 'C Programming', 'Dennis Ritchie', 'Programming', 8),
(104, 'Wings of Fire', 'APJ Abdul Kalam', 'Biography', 12),
(105, 'Java Advanced', 'James Gosling', 'Programming', 6),
(106, 'The Alchemist', 'Paulo Coelho', 'Fiction', 9);