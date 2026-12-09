package com.example.student.Service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // 1. Add Student
    public Student addStudent(Student student) {

        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        return studentRepository.save(student);
    }

    // 2. Get All Students
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    // 3. Get Student By ID
    public Student getStudentById(Long id) {

        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with ID: " + id));
    }

    // 4. Update Student
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = getStudentById(id);

        if (!existingStudent.getEmail().equals(student.getEmail())
                && studentRepository.existsByEmail(student.getEmail())) {

            throw new RuntimeException("Email already registered");
        }

        existingStudent.setStudentName(student.getStudentName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setDepartment(student.getDepartment());
        existingStudent.setSemester(student.getSemester());
        existingStudent.setPhoneNumber(student.getPhoneNumber());
        existingStudent.setPercentage(student.getPercentage());

        return studentRepository.save(existingStudent);
    }

    // 5. Delete Student
    public String deleteStudent(Long id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);

        return "Student deleted successfully";
    }

    // 6. Search Students By Department
    public List<Student> getStudentsByDepartment(String department) {

        return studentRepository.findByDepartment(department);
    }

    // 7. Get Students With Percentage Greater Than 75
    public List<Student> getStudentsAbove75() {

        return studentRepository.findByPercentageGreaterThan(75);
    }
}