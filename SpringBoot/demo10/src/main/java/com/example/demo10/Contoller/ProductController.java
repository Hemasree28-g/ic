package com.example.demo10.Contoller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {
    @GetMapping("/products")
    public String getAllProducts() {
        return "Displaying all products";
    }
    @GetMapping("/products/{id}")
    public String getProductById(@PathVariable int id) {
        return "Product ID: " + id;
    }
    @PostMapping("/products")
    public String addProduct(@RequestBody String product) {
        return "Product added successfully: " + product;
    }
    @PutMapping("/products/{id}")
    public String updateProduct(
            @PathVariable int id,
            @RequestBody String product) {

        return "Product " + id + " updated successfully: " + product;
    }
    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "Product " + id + " deleted successfully";
    }
}