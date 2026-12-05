package com.example.hos.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hos.Service.PatientService;
import com.example.hos.model.PatientEntity;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    // Register Patient
    @PostMapping
    public PatientEntity addPatient(@RequestBody PatientEntity patient) {
        return service.addPatient(patient);
    }

    // Get All Patients
    @GetMapping
    public List<PatientEntity> getAllPatients() {
        return service.getAllPatients();
    }

    // Get Patient By ID
    @GetMapping("/{id}")
    public ResponseEntity<PatientEntity> getPatientById(@PathVariable int id) {

        PatientEntity patient = service.getPatientById(id);

        if (patient == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(patient);
    }

    // Update Patient
    @PutMapping("/{id}")
    public ResponseEntity<PatientEntity> updatePatient(
            @PathVariable int id,
            @RequestBody PatientEntity patient) {

        PatientEntity updatedPatient = service.updatePatient(id, patient);

        if (updatedPatient == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedPatient);
    }

    // Delete Patient
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable int id) {

        if (service.getPatientById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        service.deletePatient(id);

        return ResponseEntity.ok("Patient deleted successfully");
    }

    // Discharge Patient
    @PutMapping("/{id}/discharge")
    public ResponseEntity<PatientEntity> dischargePatient(@PathVariable int id) {

        PatientEntity patient = service.dischargePatient(id);

        if (patient == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(patient);
    }

    // Search By Doctor
    @GetMapping("/doctor/{doctorName}")
    public List<PatientEntity> getPatientsByDoctor(
            @PathVariable String doctorName) {
        return service.getPatientsByDoctor(doctorName);
    }

    // Search By Disease
    @GetMapping("/disease/{disease}")
    public List<PatientEntity> getPatientsByDisease(
            @PathVariable String disease) {
        return service.getPatientsByDisease(disease);
    }

    // Search By Status
    @GetMapping("/status/{status}")
    public List<PatientEntity> getPatientsByStatus(
            @PathVariable String status) {
        return service.getPatientsByStatus(status);
    }

    // Search By Age
    @GetMapping("/age/above/{age}")
    public List<PatientEntity> getPatientsAboveAge(@PathVariable int age) {
        return service.getPatientsAboveAge(age);
    }
}