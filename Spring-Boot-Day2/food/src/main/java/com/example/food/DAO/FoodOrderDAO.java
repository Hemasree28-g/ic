package com.example.food.DAO;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.food.Repository.FoodOrderRepository;
import com.example.food.model.FoodOrderEntity;

@Component
public class FoodOrderDAO {

    private final FoodOrderRepository repository;

    public FoodOrderDAO(FoodOrderRepository repository) {
        this.repository = repository;
    }

    // Place Order
    public FoodOrderEntity saveOrder(FoodOrderEntity order) {
        return repository.save(order);
    }

    // Get All Orders
    public List<FoodOrderEntity> getAllOrders() {
        return repository.findAll();
    }

    // Get Order By ID
    public FoodOrderEntity getOrderById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Update Order
    public FoodOrderEntity updateOrder(FoodOrderEntity order) {
        return repository.save(order);
    }

    // Delete Order
    public void deleteOrder(int id) {
        repository.deleteById(id);
    }

    // Search By Customer
    public List<FoodOrderEntity> getOrdersByCustomer(String customerName) {
        return repository.findByCustomerName(customerName);
    }

    // Search By Status
    public List<FoodOrderEntity> getOrdersByStatus(String status) {
        return repository.findByOrderStatus(status);
    }

    // Search By Date
    public List<FoodOrderEntity> getOrdersByDate(LocalDate date) {
        return repository.findByOrderDate(date);
    }
}