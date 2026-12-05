package com.example.scholor.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.scholor.Service.ScholarshipService;
import com.example.scholor.model.ScholarshipEntity;

@RestController
@RequestMapping("/api/scholarships")
public class ScholarshipController {

    private final ScholarshipService service;

    public ScholarshipController(ScholarshipService service) 
    {
        this.service = service;
    }
    @PostMapping
    public ScholarshipEntity addScholarship(@RequestBody ScholarshipEntity scholarship) 
    {
        return service.addScholarship(scholarship);
    }
    @GetMapping
    public List<ScholarshipEntity> getAllScholarships() {
        return service.getAllScholarships();
    }
    @GetMapping("/{id}")
    public ScholarshipEntity getScholarshipById(@PathVariable Long id) 
    {
        return service.getScholarshipById(id);
    }
    @PutMapping("/{id}")
    public ScholarshipEntity updateScholarship(@PathVariable Long id,@RequestBody ScholarshipEntity scholarship) 
    {
        return service.updateScholarship(id, scholarship);
    }
    @DeleteMapping("/{id}")
    public String deleteScholarship(@PathVariable Long id)
     {
        service.deleteScholarship(id);
        return "Scholarship deleted successfully";
        
    }
}