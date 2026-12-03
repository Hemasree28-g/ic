package com.example.products.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.products.Repository.ProductRepository;
import com.example.products.model.ProductEntity;

@Component
public class ProductDAO {

    private final ProductRepository repository;

    public ProductDAO(ProductRepository repository) {
        this.repository = repository;
    }

    // Add Product
    public ProductEntity saveProduct(ProductEntity product) {
        return repository.save(product);
    }

    // Get All Products
    public List<ProductEntity> getAllProducts() {
        return repository.findAll();
    }

    // Get Product By ID
    public ProductEntity getProductById(int id) {
        return repository.findById(id).orElse(null);
    }

    // Update Product
    public ProductEntity updateProduct(ProductEntity product) {
        return repository.save(product);
    }

    // Delete Product
    public void deleteProduct(int id) {
        repository.deleteById(id);
    }

    // Search By Category
    public List<ProductEntity> getProductsByCategory(String category) {
        return repository.findByCategory(category);
    }

    // Search By Brand
    public List<ProductEntity> getProductsByBrand(String brand) {
        return repository.findByBrand(brand);
    }

    // Search Low Stock Products
    public List<ProductEntity> getLowStockProducts(int quantity) {
        return repository.findByQuantityLessThan(quantity);
    }

    // Get Available Products
    public List<ProductEntity> getAvailableProducts() {
        return repository.findByAvailabilityTrue();
    }
}