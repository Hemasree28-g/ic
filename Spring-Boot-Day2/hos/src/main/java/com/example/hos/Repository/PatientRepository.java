package com.example.hos.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.hos.model.PatientEntity;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, Integer> {

    // Retrieve patients by doctor
    List<PatientEntity> findByDoctorName(String doctorName);

    // Retrieve patients by disease
    List<PatientEntity> findByDisease(String disease);

    // Retrieve patients by status
    List<PatientEntity> findByPatientStatus(String patientStatus);

    // Retrieve patients above specified age
    List<PatientEntity> findByAgeGreaterThan(int age);
}