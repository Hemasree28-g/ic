package com.example.products.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.products.model.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {

    // Search products by category
    List<ProductEntity> findByCategory(String category);

    // Search products by brand
    List<ProductEntity> findByBrand(String brand);

    // Find products with quantity below the given amount
    List<ProductEntity> findByQuantityLessThan(int quantity);

    // Find available products
    List<ProductEntity> findByAvailabilityTrue();
}