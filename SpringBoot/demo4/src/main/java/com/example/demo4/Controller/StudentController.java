package com.example.demo4.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class StudentController {

    @GetMapping("/student")
    public String student() {
        return "Student Details: B.Tech 3rd Year";
    }

    @GetMapping("/student/name")
    public String name() {
        return "Student Name: Hemasree";
    }

    @GetMapping("/student/department")
    public String department() {
        return "Department: Computer Science and Engineering";
    }
}