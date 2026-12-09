package com.example.emp.Repository;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.emp.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Check whether an email already exists
    boolean existsByEmail(String email);

    // Check whether an email belongs to another employee
    boolean existsByEmailAndEmployeeIdNot(String email, Long employeeId);

    // Search employees by department
    List<Employee> findByDepartment(String department);

    // Find employees earning more than a specified salary
    List<Employee> findBySalaryGreaterThan(BigDecimal salary);

}