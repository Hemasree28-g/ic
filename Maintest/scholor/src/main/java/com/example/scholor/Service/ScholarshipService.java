package com.example.scholor.Service;
import java.util.List;
import org.springframework.stereotype.Service;
import com.example.scholor.DAO.ScholarshipDAO;
import com.example.scholor.model.ScholarshipEntity;

@Service
public class ScholarshipService {
    private final ScholarshipDAO dao;
    public ScholarshipService(ScholarshipDAO dao) {
        this.dao = dao;
    }
    public ScholarshipEntity addScholarship(ScholarshipEntity scholarship) {

        if (dao.existsByScholarshipName(scholarship.getScholarshipName())) {
            throw new IllegalArgumentException("Scholarshi exists");
        }
        return dao.saveScholarship(scholarship);
    }
    public List<ScholarshipEntity> getAllScholarships() {
        return dao.getAllScholarships();
    }
    public ScholarshipEntity getScholarshipById(Long id) {

        ScholarshipEntity scholarship = dao.getScholarshipById(id);
        if (scholarship == null) {
            throw new IllegalArgumentException("Scholarship not found with ID: " + id);
        }

        return scholarship;
    }
    public ScholarshipEntity updateScholarship(Long id, ScholarshipEntity scholarship) {
        ScholarshipEntity existing = getScholarshipById(id);
        if (!existing.getScholarshipName().equalsIgnoreCase(scholarship.getScholarshipName())
                && dao.existsByScholarshipName(scholarship.getScholarshipName())) {
            throw new IllegalArgumentException("Scholarship already exists");
        }
        existing.setScholarshipName(scholarship.getScholarshipName());
        existing.setScholarshipType(scholarship.getScholarshipType());
        existing.setEligibleCourse(scholarship.getEligibleCourse());
        existing.setMinimumPercentage(scholarship.getMinimumPercentage());
        existing.setScholarshipAmount(scholarship.getScholarshipAmount());
        existing.setApplicationDeadline(scholarship.getApplicationDeadline());
        existing.setScholarshipStatus(scholarship.getScholarshipStatus());

        return dao.updateScholarship(existing);
    }
    public boolean deleteScholarship(Long id) {
        getScholarshipById(id);
        dao.deleteScholarship(id);
        return true;
    }
}
