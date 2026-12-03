package com.example.students.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.students.Repository.StudentRepository;
import com.example.students.model.StudentEntity;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    // Save student
    public StudentEntity saveStudent(StudentEntity student) {
        try {
            return repository.save(student);
        } catch (Exception e) {
            System.out.println("Error while saving student: " + e.getMessage());
            throw e;
        }
    }
    // Get all students
    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }
    // Get student by ID
    public StudentEntity getStudentById(int id) {
        return repository.findById(id).orElse(null);
    }
    // Update student
    public StudentEntity updateStudent(StudentEntity student) {
        return repository.save(student);
    }
    // Delete student
    public void deleteStudent(int id) {
        repository.deleteById(id);
    }
    // Get students by department
    public List<StudentEntity> getStudentsByDepartment(String department) {
        return repository.findByDepartment(department);
    }
    // Get students by fee status
    public List<StudentEntity> getStudentsByFeeStatus(String feeStatus) {
        return repository.findByFeeStatus(feeStatus);
    }
}