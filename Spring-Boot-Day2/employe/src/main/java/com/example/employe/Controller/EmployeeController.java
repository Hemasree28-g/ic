package com.example.employe.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.employe.Service.EmployeeService;
import com.example.employe.model.EmployeeEntity;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // 1. Add Employee
    @PostMapping
    public EmployeeEntity addEmployee(@RequestBody EmployeeEntity employee) {
        return service.addEmployee(employee);
    }

    // 2. Get All Employees
    @GetMapping
    public List<EmployeeEntity> getAllEmployees() {
        return service.getAllEmployees();
    }

    // 3. Get Employee By ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeEntity> getEmployeeById(@PathVariable int id) {
        EmployeeEntity employee = service.getEmployeeById(id);

        if (employee == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(employee);
    }

    // 4. Update Employee
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeEntity> updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeEntity employee) {

        EmployeeEntity updatedEmployee = service.updateEmployee(id, employee);

        if (updatedEmployee == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedEmployee);
    }

    // 5. Delete Employee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {

        if (service.getEmployeeById(id) == null) {
            return ResponseEntity.notFound().build();
        }

        service.deleteEmployee(id);

        return ResponseEntity.ok("Employee deleted successfully");
    }

    // 6. Search By Department
    @GetMapping("/department/{department}")
    public List<EmployeeEntity> getEmployeesByDepartment(
            @PathVariable String department) {
        return service.getEmployeesByDepartment(department);
    }

    // 7. Search By Designation
    @GetMapping("/designation/{designation}")
    public List<EmployeeEntity> getEmployeesByDesignation(
            @PathVariable String designation) {
        return service.getEmployeesByDesignation(designation);
    }

    // 8. Search By Salary
    @GetMapping("/salary/above/{amount}")
    public List<EmployeeEntity> getEmployeesBySalary(
            @PathVariable double amount) {
        return service.getEmployeesBySalary(amount);
    }
}