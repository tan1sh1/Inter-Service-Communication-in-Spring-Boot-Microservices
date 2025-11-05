package com.example.demo.service;

import com.example.demo.model.Order;
import com.example.demo.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
public class OrderService {
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private OrderRepo orderRepo;

    public String orderProduct(Long productId, int quantity) {
        String url = "http://localhost:8081/api/products/verify/" + productId;
        Boolean exists = restTemplate.getForObject(url, Boolean.class);
        if (exists != null && exists) {
            Order order = new Order(productId, quantity, LocalDateTime.now());
            orderRepo.save(order);
            return "Order placed for product ID: " + productId + ", quantity: " + quantity;
        } else {
            return "Product not available for ordering.";
        }
    }
}
