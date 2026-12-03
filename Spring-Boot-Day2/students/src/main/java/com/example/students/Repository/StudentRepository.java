package com.example.students.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.students.model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

    List<StudentEntity> findByDepartment(String department);

    List<StudentEntity> findByFeeStatus(String feeStatus);

}