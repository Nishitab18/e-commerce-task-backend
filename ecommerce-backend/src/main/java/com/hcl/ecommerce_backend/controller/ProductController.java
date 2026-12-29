package com.hcl.ecommerce_backend.controller;

import com.hcl.ecommerce_backend.model.Product;
import com.hcl.ecommerce_backend.repository.ProductRepository;
import com.hcl.ecommerce_backend.exception.ProductNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Create product
    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody Product product,
                                  BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();

            result.getFieldErrors().forEach(error -> {
                errors.put(error.getField(), error.getDefaultMessage());
            });

            return ResponseEntity.badRequest().body(errors);
        }

        Product savedProduct = productRepository.save(product);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    // Get all products
    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    // Get product by ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Integer id) {
        return productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException("Product not found with id " + id)
        );
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Integer id,
                                           @Valid @RequestBody Product product,
                                           BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();

            result.getFieldErrors().forEach(error -> {
                errors.put(error.getField(), error.getDefaultMessage());
            });

            return ResponseEntity.badRequest().body(errors);
        }

        Product existingProduct = productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException("Product not found with id " + id)
        );

        existingProduct.setTitle(product.getTitle());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setImage(product.getImage());
        existingProduct.setRating(product.getRating());

        Product updatedProduct = productRepository.save(existingProduct);

        return ResponseEntity.ok(updatedProduct);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProductById(@PathVariable Integer id) {

        Product existingProduct = productRepository.findById(id).orElseThrow(() ->
                new ProductNotFoundException("Product not found with id " + id)
        );

        productRepository.delete(existingProduct);

        return ResponseEntity.ok("Product deleted successfully");
    }

    // Search by title
    @GetMapping("/search")
    public List<Product> searchProductByTitle(@RequestParam String title) {
        return productRepository.findByTitle(title);
    }

    // Search by title containing
    @GetMapping("/search/contains")
    public List<Product> findAllByTitleContainingIgnoreCase(@RequestParam String title) {
        return productRepository.findByTitleContainingIgnoreCase(title);
    }

    // Search by category
    @GetMapping("/search/category")
    public List<Product> searchByCategory(@RequestParam String category) {
        return productRepository.findByCategory(category);
    }

    // Pagination
    @GetMapping("/pagination")
    public Page<Product> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "3") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return productRepository.findAll(pageable);
    }
}
