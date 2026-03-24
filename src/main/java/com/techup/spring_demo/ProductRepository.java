package com.techup.spring_demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // ได้ findAll(), findById(), save(), delete() มาฟรีเลย
}