package com.example.java_web_ss15_b1.repository;

import com.example.java_web_ss15_b1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double price,
            Integer stockQuantity
    );
}