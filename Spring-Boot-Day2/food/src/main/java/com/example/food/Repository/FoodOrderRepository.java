package com.example.food.Repository;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.food.model.FoodOrderEntity;

@Repository
public interface FoodOrderRepository extends JpaRepository<FoodOrderEntity, Integer> {

    // Search orders by customer name
    List<FoodOrderEntity> findByCustomerName(String customerName);

    // Search orders by status
    List<FoodOrderEntity> findByOrderStatus(String orderStatus);

    // Search orders by date
    List<FoodOrderEntity> findByOrderDate(LocalDate orderDate);

}