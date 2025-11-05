package com.example.demo.controller;

import com.example.demo.dto.OrderRequestDTO;
import com.example.demo.dto.OrderResponseDTO;
import com.example.demo.model.Order;
import com.example.demo.repo.OrderRepo;
import com.example.demo.service.OrderServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private OrderServiceImpl orderServiceImpl;

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderRepo.findAll());
    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody OrderRequestDTO request) {
        OrderResponseDTO response = orderServiceImpl.createOrder(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Long id,
        @RequestParam(defaultValue = "rest") String method) {
        return orderServiceImpl.getOrderById(id)
            .map(order -> {
                OrderResponseDTO dto = new OrderResponseDTO();
                dto.setId(order.getId());
                dto.setProductId(order.getProductId());
                dto.setQuantity(order.getQuantity());
                dto.setOrderDate(order.getOrderDate());
                String paymentStatus;
                switch (method) {
                    case "webclient":
                        paymentStatus = orderServiceImpl.getPaymentStatusWebClient(order.getId());
                        break;
                    case "feign":
                        paymentStatus = "NOT_IMPLEMENTED"; // Placeholder for Feign
                        break;
                    default:
                        paymentStatus = orderServiceImpl.getPaymentStatusRestTemplate(order.getId());
                }
                dto.setPaymentStatus(paymentStatus);
                return new ResponseEntity<>(dto, HttpStatus.OK);
            })
            .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}
