create database company_datab;
use company_datab;
create table employees(
employee_id int primary key auto_increment,
employee_name varchar(100),
designation varchar(50),
department varchar(50),
salary decimal(10,2),
joining_date date
);
insert into employees values
(1,'Hema', 'Software Developer', 'IT', 45000.00, '2024-01-15'),
(2,'Navya', 'Java Developer', 'IT', 50000.00, '2023-06-10'),
(3,'Rahul', 'Team Leader', 'Development', 65000.00, '2022-03-20'),
(4,'Priya', 'HR Manager', 'HR', 55000.00, '2021-08-12'),
(5,'Kiran', 'Database Administrator', 'IT', 60000.00, '2022-11-05'),
(6,'Sneha', 'Tester', 'Testing', 40000.00, '2024-02-18'),
(7,'Arjun', 'Project Manager', 'Management', 80000.00, '2020-05-25'),
(8,'Divya', 'Business Analyst', 'Finance', 52000.00, '2023-09-14'),
(9,'Pavan', 'Web Developer', 'Development', 48000.00, '2024-04-01'),
(10,'Anu', 'System Administrator', 'IT', 57000.00, '2021-12-30');
select * from employees;