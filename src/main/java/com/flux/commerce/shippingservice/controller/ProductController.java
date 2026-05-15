package com.flux.commerce.shippingservice.controller;

import com.flux.commerce.shippingservice.model.Product;
import com.flux.commerce.shippingservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/shipping-service/products")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:5173", "https://nutvalley-portal.vercel.app"})
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Product> createProduct(
            @RequestParam("name") String name,
            @RequestParam("price") Double price,
            @RequestParam("description") String description,
            @RequestParam(value = "category", required = false) String category,
            @RequestParam("image") MultipartFile image) {

        Product savedProduct = productService.saveProduct(name, price, description, category, image);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }
}