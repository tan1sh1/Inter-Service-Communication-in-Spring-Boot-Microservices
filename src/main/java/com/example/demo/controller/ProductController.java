package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.OrderService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private RestTemplate restTemplate;

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product p) {
        return ResponseEntity.ok(productService.createProduct(p));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getById(id);
        if (product != null) {
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product p) {
        Product updated = productService.updateProduct(id, p);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    // 1. View product using RestTemplate (simulate external call)
    @GetMapping("/external/{id}")
    public ResponseEntity<Product> viewProductExternal(@PathVariable Long id) {
        String url = "http://localhost:8081/api/products/" + id;
        Product product = restTemplate.getForObject(url, Product.class);
        if (product != null) {
            return ResponseEntity.ok(product);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 2. Verify if product exists in DB
    @GetMapping("/verify/{id}")
    public ResponseEntity<Boolean> verifyProduct(@PathVariable Long id) {
        Product product = productService.getById(id);
        return ResponseEntity.ok(product != null);
    }

    // 3. Order product (calls OrderService)
    @PostMapping("/order")
    public ResponseEntity<String> orderProduct(@RequestParam Long productId, @RequestParam int quantity) {
        String result = orderService.orderProduct(productId, quantity);
        return ResponseEntity.ok(result);
    }
}
