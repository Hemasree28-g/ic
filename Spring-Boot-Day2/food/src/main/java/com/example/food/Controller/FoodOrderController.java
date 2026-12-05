package com.example.food.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.food.Service.FoodOrderService;
import com.example.food.model.FoodOrderEntity;

@RestController
@RequestMapping("/api/orders")
public class FoodOrderController {

    private final FoodOrderService service;

    public FoodOrderController(FoodOrderService service) {
        this.service = service;
    }

    // Place Order
    @PostMapping
    public FoodOrderEntity addOrder(@RequestBody FoodOrderEntity order) {
        return service.addOrder(order);
    }

    // Get All Orders
    @GetMapping
    public List<FoodOrderEntity> getAllOrders() {
        return service.getAllOrders();
    }

    // Search By Customer
    @GetMapping("/customer/{name}")
    public List<FoodOrderEntity> getOrdersByCustomer(
            @PathVariable String name) {
        return service.getOrdersByCustomer(name);
    }

    // Search By Status
    @GetMapping("/status/{status}")
    public List<FoodOrderEntity> getOrdersByStatus(
            @PathVariable String status) {
        return service.getOrdersByStatus(status);
    }

    // Search By Date
    @GetMapping("/date/{date}")
    public List<FoodOrderEntity> getOrdersByDate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.getOrdersByDate(date);
    }

    // Get Order By ID
    @GetMapping("/{id}")
    public ResponseEntity<FoodOrderEntity> getOrderById(
            @PathVariable int id) {

        FoodOrderEntity order = service.getOrderById(id);

        if (order == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(order);
    }

    // Update Order
    @PutMapping("/{id}")
    public ResponseEntity<FoodOrderEntity> updateOrder(
            @PathVariable int id,
            @RequestBody FoodOrderEntity order) {

        FoodOrderEntity updatedOrder = service.updateOrder(id, order);

        if (updatedOrder == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedOrder);
    }

    // Delete Order
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable int id) {

        boolean deleted = service.deleteOrder(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Order deleted successfully");
    }
}