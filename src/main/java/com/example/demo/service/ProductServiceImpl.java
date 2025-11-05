package com.example.demo.service;

import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.model.Product;
import com.example.demo.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo repo;

    @Override
    public Product createProduct(Product p) {
        return repo.save(p);
    }

    @Override
    public List<Product> getAll() {
        return repo.findAll();
    }

    @Override
    public Product getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }

    @Override
    public Product updateProduct(Long id, Product p) {
        Product prod = repo.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        prod.setName(p.getName());
        prod.setPrice(p.getPrice());
        prod.setStock(p.getStock());
        return repo.save(prod);
    }

    @Override
    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
}
