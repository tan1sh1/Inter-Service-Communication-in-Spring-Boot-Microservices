package com.example.demo.service;

import com.example.demo.dto.OrderRequestDTO;
import com.example.demo.dto.OrderResponseDTO;
import com.example.demo.model.Order;
import com.example.demo.repo.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Optional;

@Service
public class OrderServiceImpl {
    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private WebClient.Builder webClientBuilder;

    public OrderResponseDTO createOrder(OrderRequestDTO request) {
        Order order = new Order(request.getProductId(), request.getQuantity(), java.time.LocalDateTime.now());
        order = orderRepo.save(order);
        OrderResponseDTO response = new OrderResponseDTO();
        response.setId(order.getId());
        response.setProductId(order.getProductId());
        response.setQuantity(order.getQuantity());
        response.setOrderDate(order.getOrderDate());
        response.setPaymentStatus("NOT_FOUND");
        return response;
    }

    // Fetch payment status using RestTemplate
    public String getPaymentStatusRestTemplate(Long orderId) {
        try {
            String url = "http://localhost:8083/payments/" + orderId;
            return restTemplate.getForObject(url, String.class);
        } catch (Exception e) {
            return "NOT_FOUND";
        }
    }

    // Fetch payment status using WebClient
    public String getPaymentStatusWebClient(Long orderId) {
        try {
            return webClientBuilder.build()
                .get()
                .uri("http://localhost:8083/payments/" + orderId)
                .retrieve()
                .bodyToMono(String.class)
                .block();
        } catch (Exception e) {
            return "NOT_FOUND";
        }
    }

    // TODO: Add Feign Client implementation

    public Optional<Order> getOrderById(Long id) {
        return orderRepo.findById(id);
    }
}
