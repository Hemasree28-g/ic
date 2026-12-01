package com.example.demo9.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class StudentManagement {
    @GetMapping ("/students")
    public String getAllStudents() {
        return "Displaying all students";
    }
    @GetMapping("/students/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Student ID: " + id;
    }
    @PostMapping ("/students")
    public String addStudent(@RequestBody  String student) {
        return "Student added successfully: " + student;
    }
    @PutMapping ("/students/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody String student) {

        return "Student " + id + " updated successfully: " + student;
    }
    @DeleteMapping ("/students/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student " + id + " deleted successfully";
    }
}