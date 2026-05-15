package com.flux.commerce.shippingservice.repository;

import com.flux.commerce.shippingservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Basic CRUD is automatically implemented
}