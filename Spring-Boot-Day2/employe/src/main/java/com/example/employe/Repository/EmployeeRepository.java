package com.example.employe.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.employe.model.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Integer> {

    List<EmployeeEntity> findByDepartment(String department);

    List<EmployeeEntity> findByDesignation(String designation);

    List<EmployeeEntity> findBySalaryGreaterThan(double amount);

    boolean existsByEmail(String email);
}