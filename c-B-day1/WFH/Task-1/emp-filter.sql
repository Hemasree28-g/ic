use company_datab;
select * from employees;
select * from employees where salary>40000;
SELECT * FROM employees WHERE department = 'IT';
select * from employees where salary between 30000 and 60000;
SELECT * FROM employees WHERE department IN ('HR', 'Finance');
SELECT * FROM employees WHERE joining_date > '2024-01-01';