package com.example.students.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.students.DAO.StudentDAO;
import com.example.students.model.StudentEntity;

@Service
public class StudentService {

    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    // Add student
    public StudentEntity addStudent(StudentEntity student) {
        return dao.saveStudent(student);
    }

    // Get all students
    public List<StudentEntity> getAllStudents() {
        return dao.getAllStudents();
    }

    // Get student by ID
    public StudentEntity getStudentById(int id) {
        return dao.getStudentById(id);
    }

    // Update student
    public StudentEntity updateStudent(int id, StudentEntity student) {

        StudentEntity oldData = dao.getStudentById(id);

        if (oldData == null) {
            return null;
        }

        oldData.setStudentName(student.getStudentName());
        oldData.setEmail(student.getEmail());
        oldData.setPhoneNumber(student.getPhoneNumber());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmissionDate(student.getAdmissionDate());
        oldData.setFeeStatus(student.getFeeStatus());

        return dao.updateStudent(oldData);
    }

    // Delete student
    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    // Get students by department
    public List<StudentEntity> getStudentsByDepartment(String department) {
        return dao.getStudentsByDepartment(department);
    }

    // Get students by fee status
    public List<StudentEntity> getStudentsByFeeStatus(String feeStatus) {
        return dao.getStudentsByFeeStatus(feeStatus);
    }
}