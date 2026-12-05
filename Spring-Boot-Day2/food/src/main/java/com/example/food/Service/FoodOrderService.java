package com.example.food.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.food.DAO.FoodOrderDAO;
import com.example.food.model.FoodOrderEntity;

@Service
public class FoodOrderService {

    private final FoodOrderDAO dao;

    public FoodOrderService(FoodOrderDAO dao) {
        this.dao = dao;
    }

    // Validate Order
    private void validateOrder(FoodOrderEntity order) {

        if (order.getCustomerName() == null || order.getCustomerName().isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (order.getPhoneNumber() == null || order.getPhoneNumber().isBlank()) {
            throw new IllegalArgumentException("Phone number is required");
        }

        if (order.getFoodName() == null || order.getFoodName().isBlank()) {
            throw new IllegalArgumentException("Food name is required");
        }

        if (order.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        if (order.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
    }

    // Validate Order Status
    private void validateStatus(String status) {

        if (status == null || status.isBlank()) {
            return;
        }

        List<String> validStatuses = List.of(
            "PENDING",
            "PREPARING",
            "DELIVERED",
            "CANCELLED"
        );

        if (!validStatuses.contains(status.toUpperCase())) {
            throw new IllegalArgumentException("Invalid order status");
        }
    }

    // Place Order
    public FoodOrderEntity addOrder(FoodOrderEntity order) {

        validateOrder(order);
        validateStatus(order.getOrderStatus());

        order.setTotalAmount(order.getQuantity() * order.getPrice());

        if (order.getOrderStatus() == null || order.getOrderStatus().isBlank()) {
            order.setOrderStatus("PENDING");
        } else {
            order.setOrderStatus(order.getOrderStatus().toUpperCase());
        }

        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDate.now());
        }

        return dao.saveOrder(order);
    }

    // Get All Orders
    public List<FoodOrderEntity> getAllOrders() {
        return dao.getAllOrders();
    }

    // Get Order By ID
    public FoodOrderEntity getOrderById(int id) {
        return dao.getOrderById(id);
    }

    // Update Order
    public FoodOrderEntity updateOrder(int id, FoodOrderEntity order) {

        FoodOrderEntity existingOrder = dao.getOrderById(id);

        if (existingOrder == null) {
            return null;
        }

        validateOrder(order);
        validateStatus(order.getOrderStatus());

        existingOrder.setCustomerName(order.getCustomerName());
        existingOrder.setPhoneNumber(order.getPhoneNumber());
        existingOrder.setFoodName(order.getFoodName());
        existingOrder.setQuantity(order.getQuantity());
        existingOrder.setPrice(order.getPrice());

        existingOrder.setTotalAmount(
            order.getQuantity() * order.getPrice()
        );

        if (order.getOrderStatus() != null && !order.getOrderStatus().isBlank()) {
            existingOrder.setOrderStatus(order.getOrderStatus().toUpperCase());
        }

        if (order.getOrderDate() != null) {
            existingOrder.setOrderDate(order.getOrderDate());
        }

        return dao.updateOrder(existingOrder);
    }

    // Delete Order
    public boolean deleteOrder(int id) {

        FoodOrderEntity order = dao.getOrderById(id);

        if (order == null) {
            return false;
        }

        dao.deleteOrder(id);
        return true;
    }

    // Search By Customer
    public List<FoodOrderEntity> getOrdersByCustomer(String name) {
        return dao.getOrdersByCustomer(name);
    }

    // Search By Status
    public List<FoodOrderEntity> getOrdersByStatus(String status) {
        validateStatus(status);
        return dao.getOrdersByStatus(status.toUpperCase());
    }

    // Search By Date
    public List<FoodOrderEntity> getOrdersByDate(LocalDate date) {
        return dao.getOrdersByDate(date);
    }
}