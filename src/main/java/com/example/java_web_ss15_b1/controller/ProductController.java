package com.example.java_web_ss15_b1.controller;

import com.example.java_web_ss15_b1.entity.Product;
import com.example.java_web_ss15_b1.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @GetMapping("/filter")
    public List<Product> filterProducts(
            @RequestParam String category,
            @RequestParam Double maxPrice
    ) {
        return productService.filterProducts(category, maxPrice);
    }
}