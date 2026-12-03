package com.example.demoday2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoday2.model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {
    
}
