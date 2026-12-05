package com.example.vehical.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.vehical.Repository.VehicleServiceRepository;
import com.example.vehical.model.VehicleServiceEntity;

@Component 
public class VehicleServiceDAO {
    private final VehicleServiceRepository repository;
    public VehicleServiceDAO(VehicleServiceRepository repository){
        this.repository=repository;
    }
    //post
    public VehicleServiceEntity saveService(VehicleServiceEntity service){
        return repository.save(service);
    }
    //get all service
    public List<VehicleServiceEntity>  getAllServices(){
        return repository.findAll();
    }
    //get by id
    public VehicleServiceEntity getServiceById(int id) {
        return repository.findById(id).orElse(null);
    }
    //update
    public VehicleServiceEntity updateService(VehicleServiceEntity service){
        return repository.save(service);
    }
    //delete
    public void deleteService(int id){
        repository.deleteById(id);
    }
    //by vehicle
    public List<VehicleServiceEntity> getByvechicalNumber(String vechicalNumber){
        return repository.findByVehicleNumber(vechicalNumber);
    }
    //status
    public List<VehicleServiceEntity> getServicesByStatus(String status){
        return repository.findByServiceStatus(status);
    }
    //by customer
    public List<VehicleServiceEntity> getServiceBycustomer(String customerName){
        return repository.findByCustomerName(customerName);
    }
    public List<VehicleServiceEntity> getPendingServices() {
    return repository.findByServiceStatusIgnoreCase("PENDING");
}
}
