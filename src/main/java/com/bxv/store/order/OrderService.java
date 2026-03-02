package com.bxv.store.order;

import com.bxv.store.payments.PaymentService;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

//@Service
public class OrderService {

    private PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("Order Service Created");
    }

    @PostConstruct
    public void init() {
        System.out.println("Order Service Post Construct");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("Order Service PreDestroy");
    }

    public void placeOrder() {
        paymentService.processPayment(10);
    }
}
