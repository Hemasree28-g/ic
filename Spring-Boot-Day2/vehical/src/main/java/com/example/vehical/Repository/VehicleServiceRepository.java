package com.example.vehical.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.vehical.model.VehicleServiceEntity;

@Repository
public interface VehicleServiceRepository extends JpaRepository<VehicleServiceEntity, Integer> {

    // Search services by vehicle number
    List<VehicleServiceEntity> findByVehicleNumber(String vehicleNumber);

    // Search services by customer name
    List<VehicleServiceEntity> findByCustomerName(String customerName);

    // Search services by status
    List<VehicleServiceEntity> findByServiceStatus(String serviceStatus);

    // Retrieve all pending services
    List<VehicleServiceEntity> findByServiceStatusIgnoreCase(String serviceStatus);
}