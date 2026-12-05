package com.example.scholor.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.scholor.model.ScholarshipEntity;

@Repository
public interface ScholarshipRepository extends JpaRepository<ScholarshipEntity, Long> {
    boolean existsByScholarshipName(String scholarshipName);

}