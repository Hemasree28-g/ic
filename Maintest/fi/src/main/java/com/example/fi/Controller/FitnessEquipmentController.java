package com.example.fi.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fi.Service.FitnessEquipmentService;
import com.example.fi.model.FitnessEquipmentEntity;

@RestController
@RequestMapping("/api/fitness-equipment")
public class FitnessEquipmentController {

    private final FitnessEquipmentService service;

    public FitnessEquipmentController(FitnessEquipmentService service) {
        this.service = service;
    }
    @PostMapping
    public FitnessEquipmentEntity addEquipment(@RequestBody FitnessEquipmentEntity equipment) {
        return service.addEquipment(equipment);
    }
    @GetMapping
    public List<FitnessEquipmentEntity> getAllEquipment() {
        return service.getAllEquipment();
    }
    @GetMapping("/{id}")
    public FitnessEquipmentEntity getEquipmentById(@PathVariable Long id) {
        return service.getEquipmentById(id);
    }
    @PutMapping("/{id}")
    public FitnessEquipmentEntity updateEquipment( @PathVariable Long id,@RequestBody FitnessEquipmentEntity equipment) {
        return service.updateEquipment(id, equipment);
    }
    @DeleteMapping("/{id}")
    public String deleteEquipment(@PathVariable Long id) {
        service.deleteEquipment(id);
        return "Fitness equipment deleted successfully";
    }
}