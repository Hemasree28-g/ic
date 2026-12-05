package com.example.scholor.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.scholor.Repository.ScholarshipRepository;
import com.example.scholor.model.ScholarshipEntity;

@Component
public class ScholarshipDAO {

    private final ScholarshipRepository repository;

    public ScholarshipDAO(ScholarshipRepository repository) {
        this.repository = repository;
    }
    public ScholarshipEntity saveScholarship(ScholarshipEntity scholarship) {
        return repository.save(scholarship);
    }
    public List<ScholarshipEntity> getAllScholarships() {
        return repository.findAll();
    }
    public ScholarshipEntity getScholarshipById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public ScholarshipEntity updateScholarship(ScholarshipEntity scholarship) {
        return repository.save(scholarship);
    }
    public void deleteScholarship(Long id) {
        repository.deleteById(id);
    }
    public boolean existsByScholarshipName(String scholarshipName) {
        return repository.existsByScholarshipName(scholarshipName);
    }
}