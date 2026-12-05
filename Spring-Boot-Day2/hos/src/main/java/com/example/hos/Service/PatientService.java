package com.example.hos.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.hos.DAO.PatientDAO;
import com.example.hos.model.PatientEntity;

@Service
public class PatientService {

    private final PatientDAO dao;

    public PatientService(PatientDAO dao) {
        this.dao = dao;
    }

    // Register Patient
    public PatientEntity addPatient(PatientEntity patient) {

        if (patient.getPatientName() == null ||
                patient.getPatientName().trim().isEmpty()) {
            throw new RuntimeException("Patient name is required");
        }

        if (patient.getAge() <= 0 || patient.getAge() > 120) {
            throw new RuntimeException("Enter a valid patient age");
        }
        patient.setPatientStatus("ADMITTED");

        return dao.savePatient(patient);
    }

    // Get All Patients
    public List<PatientEntity> getAllPatients() {
        return dao.getAllPatients();
    }
    // Get Patient By ID
    public PatientEntity getPatientById(int id) {
        return dao.getPatientById(id);
    }

    // Update Patient
    public PatientEntity updatePatient(int id, PatientEntity patient) {

        PatientEntity oldData = dao.getPatientById(id);

        if (oldData == null) {
            return null;
        }

        if (patient.getPatientName() == null ||
                patient.getPatientName().trim().isEmpty()) {
            throw new RuntimeException("Patient name is required");
        }

        if (patient.getAge() <= 0 || patient.getAge() > 120) {
            throw new RuntimeException("Enter a valid patient age");
        }

        oldData.setPatientName(patient.getPatientName());
        oldData.setAge(patient.getAge());
        oldData.setGender(patient.getGender());
        oldData.setPhoneNumber(patient.getPhoneNumber());
        oldData.setDisease(patient.getDisease());
        oldData.setDoctorName(patient.getDoctorName());
        oldData.setAdmissionDate(patient.getAdmissionDate());
        oldData.setRoomNumber(patient.getRoomNumber());
        oldData.setPatientStatus(patient.getPatientStatus());
        return dao.updatePatient(oldData);
    }
    // Discharge Patient
    public PatientEntity dischargePatient(int id) {

        PatientEntity patient = dao.getPatientById(id);

        if (patient == null) {
            return null;
        }

        patient.setPatientStatus("DISCHARGED");

        return dao.updatePatient(patient);
    }

    // Delete Patient
    public void deletePatient(int id) {
        dao.deletePatient(id);
    }

    // Search By Doctor
    public List<PatientEntity> getPatientsByDoctor(String doctorName) {
        return dao.getPatientsByDoctor(doctorName);
    }

    // Search By Disease
    public List<PatientEntity> getPatientsByDisease(String disease) {
        return dao.getPatientsByDisease(disease);
    }

    // Search By Status
    public List<PatientEntity> getPatientsByStatus(String status) {
        return dao.getPatientsByStatus(status);
    }

    // Search By Age
    public List<PatientEntity> getPatientsAboveAge(int age) {
        return dao.getPatientsAboveAge(age);
    }
}