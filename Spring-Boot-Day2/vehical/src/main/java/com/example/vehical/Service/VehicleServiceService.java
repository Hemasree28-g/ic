package com.example.vehical.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.vehical.DAO.VehicleServiceDAO;
import com.example.vehical.model.VehicleServiceEntity;

@Service
public class VehicleServiceService {

    private final VehicleServiceDAO dao;

    public VehicleServiceService(VehicleServiceDAO dao) {
        this.dao = dao;
    }

    // Validate service
    private void validateService(VehicleServiceEntity service) {

        if (service.getCustomerName() == null ||
                service.getCustomerName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (service.getVehicleNumber() == null ||
                service.getVehicleNumber().isBlank()) {
            throw new IllegalArgumentException("Vehicle number is required");
        }

        if (service.getServiceCharge() < 0) {
            throw new IllegalArgumentException(
                    "Service charge cannot be negative");
        }

        if (service.getServiceStatus() == null ||
                service.getServiceStatus().isBlank()) {
            service.setServiceStatus("PENDING");
        }

        String status = service.getServiceStatus().toUpperCase();

        if (!status.equals("PENDING") &&
                !status.equals("IN_PROGRESS") &&
                !status.equals("COMPLETED")) {
            throw new IllegalArgumentException("Invalid service status");
        }

        service.setServiceStatus(status);
    }

    // POST - Add service
    public VehicleServiceEntity addService(VehicleServiceEntity service) {
        validateService(service);
        return dao.saveService(service);
    }

    // GET - All services
    public List<VehicleServiceEntity> getAllServices() {
        return dao.getAllServices();
    }

    // GET - Service by ID
    public VehicleServiceEntity getServiceById(int id) {
        return dao.getServiceById(id);
    }

    // PUT - Update service
    public VehicleServiceEntity updateService(
            int id, VehicleServiceEntity service) {

        VehicleServiceEntity existing = dao.getServiceById(id);

        if (existing == null) {
            return null;
        }

        validateService(service);

        service.setId(id);

        return dao.updateService(service);
    }

    // DELETE - Delete service
    public boolean deleteService(int id) {

        VehicleServiceEntity existing = dao.getServiceById(id);

        if (existing == null) {
            return false;
        }

        dao.deleteService(id);
        return true;
    }

    // Search by vehicle number
    public List<VehicleServiceEntity> getServicesByVehicle(
            String vehicleNumber) {
        return dao.getByvechicalNumber(vehicleNumber);
    }

    // Search by customer
    public List<VehicleServiceEntity> getServicesByCustomer(
            String customerName) {
        return dao.getServiceBycustomer(customerName);
    }

    // Search by status
    public List<VehicleServiceEntity> getServicesByStatus(String status) {
        return dao.getServicesByStatus(status.toUpperCase());
    }

    // Get pending services
    public List<VehicleServiceEntity> getPendingServices() {
        return dao.getPendingServices();
    }
}