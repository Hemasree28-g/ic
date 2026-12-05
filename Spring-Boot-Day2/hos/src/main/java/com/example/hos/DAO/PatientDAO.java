package com.example.hos.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.hos.Repository.PatientRepository;
import com.example.hos.model.PatientEntity;

@Component
public class PatientDAO {

    private final PatientRepository repository;

    public PatientDAO(PatientRepository repository) {
        this.repository = repository;
    }

    // Add Patient
    public PatientEntity savePatient(PatientEntity patient) {
        return repository.save(patient);
    }

    // Get All Patients
    public List<PatientEntity> getAllPatients() {
        return repository.findAll();
    }

    // Get Patient By ID
    public PatientEntity getPatientById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Update Patient
    public PatientEntity updatePatient(PatientEntity patient) {
        return repository.save(patient);
    }

    // Delete Patient
    public void deletePatient(int id) {
        repository.deleteById(id);
    }

    // Search By Doctor Name
    public List<PatientEntity> getPatientsByDoctor(String doctorName) {
        return repository.findByDoctorName(doctorName);
    }

    // Search By Disease
    public List<PatientEntity> getPatientsByDisease(String disease) {
        return repository.findByDisease(disease);
    }

    // Search By Patient Status
    public List<PatientEntity> getPatientsByStatus(String status) {
        return repository.findByPatientStatus(status);
    }

    // Search By Age
    public List<PatientEntity> getPatientsAboveAge(int age) {
        return repository.findByAgeGreaterThan(age);
    }
}