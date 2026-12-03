package com.example.students.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.students.Service.StudentService;
import com.example.students.model.StudentEntity;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // POST - Add student
    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);
    }

    // GET - Get all students
    @GetMapping
    public List<StudentEntity> getAllStudents() {
        return service.getAllStudents();
    }

    // GET - Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentEntity> getStudentById(@PathVariable int id) {
        StudentEntity student = service.getStudentById(id);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);
    }

    // PUT - Update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentEntity> updateStudent(
            @PathVariable int id,
            @RequestBody StudentEntity student) {

        StudentEntity updatedStudent = service.updateStudent(id, student);

        if (updatedStudent == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedStudent);
    }

    // DELETE - Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        if (service.getStudentById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        service.deleteStudent(id);

        return ResponseEntity.ok("Student deleted successfully");
    }

    // GET - Search by department
    @GetMapping("/department/{department}")
    public List<StudentEntity> getStudentsByDepartment(
            @PathVariable String department) {

        return service.getStudentsByDepartment(department);
    }

    // GET - Search by fee status
    @GetMapping("/fee-status/{status}")
    public List<StudentEntity> getStudentsByFeeStatus(
            @PathVariable("status") String feeStatus) {

        return service.getStudentsByFeeStatus(feeStatus);
    }
}