package com.example.employe.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.employe.Repository.EmployeeRepository;
import com.example.employe.model.EmployeeEntity;

@Component
public class EmployeeDAO {

    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Add Employee
    public EmployeeEntity saveEmployee(EmployeeEntity employee) {
        return repository.save(employee);
    }

    // Get All Employees
    public List<EmployeeEntity> getAllEmployees() {
        return repository.findAll();
    }

    // Get Employee By ID
    public EmployeeEntity getEmployeeById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Update Employee
    public EmployeeEntity updateEmployee(EmployeeEntity employee) {
        return repository.save(employee);
    }

    // Delete Employee
    public void deleteEmployee(int id) {
        repository.deleteById(id);
    }

    // Search By Department
    public List<EmployeeEntity> getEmployeesByDepartment(String department) {
        return repository.findByDepartment(department);
    }

    // Search By Designation
    public List<EmployeeEntity> getEmployeesByDesignation(String designation) {
        return repository.findByDesignation(designation);
    }

    // Search By Salary
    public List<EmployeeEntity> getEmployeesBySalary(double amount) {
        return repository.findBySalaryGreaterThan(amount);
    }

    // Check Duplicate Email
    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }
}