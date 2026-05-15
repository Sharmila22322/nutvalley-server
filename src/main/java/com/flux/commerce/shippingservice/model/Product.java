package com.flux.commerce.shippingservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @UuidGenerator // Automatically generates a UUID when saving
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT") // Good for long descriptions
    private String description;

    @Column(nullable = false)
    private Double price;

    private String imageUrl;

    private String category; // Optional by default in JPA
}