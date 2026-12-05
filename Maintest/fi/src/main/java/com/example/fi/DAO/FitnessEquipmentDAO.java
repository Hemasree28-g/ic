package com.example.fi.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.fi.Repository.FitnessEquipmentRepository;
import com.example.fi.model.FitnessEquipmentEntity;

@Component
public class FitnessEquipmentDAO {

    private final FitnessEquipmentRepository repository;

    public FitnessEquipmentDAO(FitnessEquipmentRepository repository) {
        this.repository = repository;
    }
    public FitnessEquipmentEntity saveEquipment(FitnessEquipmentEntity equipment) {
        return repository.save(equipment);
    }
    public List<FitnessEquipmentEntity> getAllEquipment() {
        return repository.findAll();
    }
    public FitnessEquipmentEntity getEquipmentById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public FitnessEquipmentEntity updateEquipment(FitnessEquipmentEntity equipment) {
        return repository.save(equipment);
    }
    public void deleteEquipment(Long id) {
        repository.deleteById(id);
    }
    public boolean existsByEquipmentCode(String equipmentCode) {
        return repository.existsByEquipmentCode(equipmentCode);
    }
}