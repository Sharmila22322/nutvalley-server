package com.flux.commerce.shippingservice.service;

import com.flux.commerce.shippingservice.model.Product;
import com.flux.commerce.shippingservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    // Final fields are required for Lombok's @RequiredArgsConstructor to work
    private final ProductRepository productRepository;
    private final FileStorageService fileStorageService;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product saveProduct(String name,
                               Double price,
                               String description,
                               String category,
                               MultipartFile file) {

        // 1. Handle File
        String fileName = fileStorageService.save(file);

        // 2. Build Object
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setDescription(description);
        product.setCategory(category); // Can be null
        product.setImageUrl("/uploads/products/" + fileName);

        return productRepository.save(product);
    }
}