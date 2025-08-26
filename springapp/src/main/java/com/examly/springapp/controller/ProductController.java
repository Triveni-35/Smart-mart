package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.ProductDTO;
import com.examly.springapp.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProductDTO> addProduct(@RequestBody @Valid ProductDTO product) {
        log.info("Attempting to add product: {}", product);
        product = productService.addProduct(product);

        if (product != null) {
            log.info("Product added successfully: {}", product);
            return ResponseEntity.status(201).body(product);
        } else {
            log.error("Failed to add product: {}", product);
            return ResponseEntity.status(409).body(null);
        }
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@Valid @RequestBody ProductDTO product, @PathVariable Long id) {
        log.info("Attempting to update product with ID {}: {}", id, product);
        product = productService.updateProduct(product, id);

        if (product != null) {
            log.info("Product updated successfully: {}", product);
            return ResponseEntity.status(200).body(product);
        } else {
            log.error("Product with ID {} not found for update", id);
            return ResponseEntity.status(404).body(null);
        }
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        log.info("Fetching product with ID {}", id);
        ProductDTO product = productService.getProductById(id);

        if (product != null) {
            log.info("Product found: {}", product);
            return ResponseEntity.status(200).body(product);
        } else {
            log.error("Product with ID {} not found", id);
            return ResponseEntity.status(404).body(null);
        }
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        log.info("Deleting product with ID {}", id);
        productService.deleteProduct(id);
        log.info("Product with ID {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/category/{category}")
    public ResponseEntity<List<ProductDTO>> getProductsByCategory(@PathVariable String category) {
        log.info("Fetching products in category: {}", category);
        List<ProductDTO> products = productService.getProductsByCategory(category);

        if (!products.isEmpty()) {
            log.info("Found {} products in category {}", products.size(), category);
            return ResponseEntity.status(200).body(products);
        } else {
            log.error("No products found in category {}", category);
            return ResponseEntity.status(404).body(null);
        }
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        log.info("Fetching all products");
        List<ProductDTO> products = productService.getAllProducts();

        if (!products.isEmpty()) {
            log.info("Found {} products", products.size());
            return ResponseEntity.status(200).body(products);
        } else {
            log.error("No products found");
            return ResponseEntity.status(400).body(products);
        }
    }

    @PreAuthorize("hasAnyRole('USER')")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProductDTO>> getProductsByUserId(@PathVariable Long userId){
        log.info("Fetching products by user ID {}", userId);
        List<ProductDTO> products = productService.getProductsByUserId(userId);
        if (!products.isEmpty()) {
            log.info("Found {} products", products.size());
            return ResponseEntity.status(200).body(products);
        } else {
            log.error("No products found");
            return ResponseEntity.status(400).body(null);
        }
    }

    // adding code
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/paging/category/{category}")
    public ResponseEntity<Page<ProductDTO>> getProductsByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "2") int size) {

        Page<ProductDTO> products = productService.getProductsByCategory(category, page, size);
        return ResponseEntity.status(200).body(products);
    }
  

}
