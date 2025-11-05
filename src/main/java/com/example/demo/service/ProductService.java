package com.example.demo.service;

import com.example.demo.model.Product;
import java.util.List;

public interface ProductService {
    Product createProduct(Product p);
    List<Product> getAll();
    Product getById(Long id);
    Product updateProduct(Long id, Product p);
    void deleteProduct(Long id);
}
