package com.example.employe.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employe.DAO.EmployeeDAO;
import com.example.employe.model.EmployeeEntity;

@Service
public class EmployeeService {

    private final EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

    // Add Employee
    public EmployeeEntity addEmployee(EmployeeEntity employee) {

        if (employee.getSalary() <= 0) {
            throw new RuntimeException("Salary must be greater than zero");
        }

        if (dao.emailExists(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        return dao.saveEmployee(employee);
    }

    // Get All Employees
    public List<EmployeeEntity> getAllEmployees() {
        return dao.getAllEmployees();
    }

    // Get Employee By ID
    public EmployeeEntity getEmployeeById(int id) {
        return dao.getEmployeeById(id);
    }

    // Update Employee
    public EmployeeEntity updateEmployee(int id, EmployeeEntity employee) {

        EmployeeEntity oldData = dao.getEmployeeById(id);

        if (oldData == null) {
            return null;
        }

        if (employee.getSalary() <= 0) {
            throw new RuntimeException("Salary must be greater than zero");
        }

        if (!oldData.getEmail().equals(employee.getEmail())
                && dao.emailExists(employee.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        oldData.setEmployeeName(employee.getEmployeeName());
        oldData.setEmail(employee.getEmail());
        oldData.setPhoneNumber(employee.getPhoneNumber());
        oldData.setDesignation(employee.getDesignation());
        oldData.setDepartment(employee.getDepartment());
        oldData.setSalary(employee.getSalary());
        oldData.setJoiningDate(employee.getJoiningDate());
        oldData.setEmploymentStatus(employee.getEmploymentStatus());

        return dao.updateEmployee(oldData);
    }

    // Delete Employee
    public void deleteEmployee(int id) {
        dao.deleteEmployee(id);
    }

    // Search By Department
    public List<EmployeeEntity> getEmployeesByDepartment(String department) {
        return dao.getEmployeesByDepartment(department);
    }

    // Search By Designation
    public List<EmployeeEntity> getEmployeesByDesignation(String designation) {
        return dao.getEmployeesByDesignation(designation);
    }

    // Search By Salary
    public List<EmployeeEntity> getEmployeesBySalary(double amount) {
        return dao.getEmployeesBySalary(amount);
    }
}