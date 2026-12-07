create database student_db;
use student_db;
create table students(
student_id int primary key auto_increment,
student_name varchar(100),
email varchar(50) unique,
department varchar(50),
age int,
marks decimal(5,2)
);
desc students;
insert into students values 
(1,'Hema', 'hemasree@gmail.com', 'CSE', 19, 80.00),
(2,'Navya', 'navyasree@gmail.com', 'CSE', 20, 90.00),
(3,'Thassu', 'priya@gmail.com', 'ECE', 21, 85.50),
(4,'Sneha', 'rahul@gmail.com', 'IT', 22, 75.00),
(5,'Keerthi', 'kiran@gmail.com', 'EEE', 20, 88.00),
(6,'Meghana', 'sneha@gmail.com', 'CSE', 19, 92.50),
(7,'Hithu', 'arjun@gmail.com', 'MECH', 23, 70.00),
(8,'Deepu', 'divya@gmail.com', 'IT', 21, 95.00),
(9,'Teja', 'pavan@gmail.com', 'ECE', 22, 78.50),
(10,'Reddy', 'anu@gmail.com', 'CIVIL', 20, 82.00);
select * from students;
