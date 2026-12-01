package com.example.demo11.Contoller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;

@RestController 
public class EmployeeMAnagement{
    @GetMapping("/employees")
    public String getAllEmployees() {
        return "Displaying all employees";
    }
    @GetMapping ("/employees/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Employee ID: " + id;
    }
    @PostMapping("/employees")
    public String addEmployee(@RequestBody String employee) {
        return "Employee added successfully: " + employee;
    }
    @PutMapping ("/employees/{id}")
    public String updateSalary(
            @PathVariable int id,
            @RequestBody double salary) {

        return "Employee ID: " + id +
               " Salary updated to: " + salary;
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee " + id + " deleted successfully";
    }
}
