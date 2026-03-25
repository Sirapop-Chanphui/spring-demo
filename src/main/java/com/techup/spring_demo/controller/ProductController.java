package com.techup.spring_demo.controller;

import org.springframework.web.bind.annotation.*;

import com.techup.spring_demo.entity.Product;
import com.techup.spring_demo.repository.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET /api/products — ดึงทั้งหมด
    @GetMapping
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // GET /api/products/1 — ดึงตาม id
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productRepository.findById(id).orElse(null);
    }
}
