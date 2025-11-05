package com.example.demo.service;

import com.example.demo.model.Payment;
import java.util.Optional;

public interface PaymentService {
    Payment createPayment(Payment payment);
    Optional<Payment> getPaymentByOrderId(Long orderId);
}

