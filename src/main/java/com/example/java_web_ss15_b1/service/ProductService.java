package com.example.java_web_ss15_b1.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import com.example.java_web_ss15_b1.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> filter(String category, Double maxPrice) {
        return repo.findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
                category,
                maxPrice,
                0
        );
    }

    public List<com.example.java_web_ss15_b1.entity.Product> filterProducts(String category, Double maxPrice) {
        return List.of();
    }
}