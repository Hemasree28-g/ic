package com.example.fi.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fi.model.FitnessEquipmentEntity;

@Repository
public interface FitnessEquipmentRepository
        extends JpaRepository<FitnessEquipmentEntity, Long> {

    // Check duplicate equipment code
    boolean existsByEquipmentCode(String equipmentCode);

}