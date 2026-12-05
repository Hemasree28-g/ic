package com.example.fi.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.fi.DAO.FitnessEquipmentDAO;
import com.example.fi.model.FitnessEquipmentEntity;

@Service
public class FitnessEquipmentService {

    private final FitnessEquipmentDAO dao;

    public FitnessEquipmentService(FitnessEquipmentDAO dao) {
        this.dao = dao;
    }
    public FitnessEquipmentEntity addEquipment(FitnessEquipmentEntity equipment) {

        if (dao.existsByEquipmentCode(equipment.getEquipmentCode())) {
            throw new IllegalArgumentException("Equipment code already exists");
        }

        return dao.saveEquipment(equipment);
    }
    public List<FitnessEquipmentEntity> getAllEquipment() {
        return dao.getAllEquipment();
    }
    public FitnessEquipmentEntity getEquipmentById(Long id) {

        FitnessEquipmentEntity equipment = dao.getEquipmentById(id);

        if (equipment == null) {
            throw new IllegalArgumentException("Equipment not found with ID: " + id);
        }

        return equipment;
    }
    public FitnessEquipmentEntity updateEquipment(Long id, FitnessEquipmentEntity equipment) {

        FitnessEquipmentEntity existing = getEquipmentById(id);

        if (!existing.getEquipmentCode().equalsIgnoreCase(equipment.getEquipmentCode())
                && dao.existsByEquipmentCode(equipment.getEquipmentCode())) {
            throw new IllegalArgumentException("Equipment code already exists");
        }

        existing.setEquipmentName(equipment.getEquipmentName());
        existing.setEquipmentCategory(equipment.getEquipmentCategory());
        existing.setBrand(equipment.getBrand());
        existing.setEquipmentCode(equipment.getEquipmentCode());
        existing.setRentalPricePerDay(equipment.getRentalPricePerDay());
        existing.setAvailableQuantity(equipment.getAvailableQuantity());
        existing.setEquipmentCondition(equipment.getEquipmentCondition());
        existing.setAvailabilityStatus(equipment.getAvailabilityStatus());

        return dao.updateEquipment(existing);
    }
    public boolean deleteEquipment(Long id) {

        getEquipmentById(id);

        dao.deleteEquipment(id);

        return true;
    }
}