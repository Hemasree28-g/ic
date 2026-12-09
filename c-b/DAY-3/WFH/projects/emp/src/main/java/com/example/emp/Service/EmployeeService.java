package com.example.emp.Service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.emp.model.Employee;
import com.example.emp.Repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // Constructor injection
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // 1. Add Employee
    public Employee addEmployee(Employee employee) {

        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        employee.setEmployeeId(null);

        return employeeRepository.save(employee);
    }

    // 2. Get All Employees
    public List<Employee> getAllEmployees() {

        return employeeRepository.findAll();
    }

    // 3. Get Employee By ID
    public Employee getEmployeeById(Long id) {

        return employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with ID: " + id));
    }

    // 4. Update Employee
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee = getEmployeeById(id);

        if (employeeRepository.existsByEmailAndEmployeeIdNot(
                employee.getEmail(), id)) {

            throw new RuntimeException("Email already registered");
        }

        existingEmployee.setEmployeeName(employee.getEmployeeName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setDesignation(employee.getDesignation());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setJoiningDate(employee.getJoiningDate());

        return employeeRepository.save(existingEmployee);
    }

    // 5. Delete Employee
    public String deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        employeeRepository.delete(employee);

        return "Employee deleted successfully";
    }

    // 6. Search Employees By Department
    public List<Employee> getEmployeesByDepartment(String department) {

        return employeeRepository.findByDepartment(department);
    }

    // 7. Get Employees Earning More Than 50000
    public List<Employee> getEmployeesAbove50000() {

        return employeeRepository.findBySalaryGreaterThan(
                new BigDecimal("50000"));
    }

    // 8. Update Employee Salary
    public Employee updateSalary(Long id, BigDecimal salary) {

        Employee employee = getEmployeeById(id);

        employee.setSalary(salary);

        return employeeRepository.save(employee);
    }
}