package com.example.ordersystem.Controller;

import com.example.ordersystem.model.Order;
import com.example.ordersystem.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Order order) {

        if (order.getCustomerId() == null || order.getCustomerId().isEmpty())
            return ResponseEntity.badRequest().body("CustomerId required");

        if (order.getProduct() == null || order.getProduct().isEmpty())
            return ResponseEntity.badRequest().body("Product required");

        if (order.getAmount() <= 0)
            return ResponseEntity.badRequest().body("Amount must be > 0");

        Order saved = service.createOrder(order);

        return ResponseEntity.status(201)
                .body(Map.of(
                        "orderId", saved.getOrderId(),
                        "status", "CREATED"
                ));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<?> getOrder(@PathVariable String orderId) {

        Order order = service.getOrder(orderId);

        if (order == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(order);
    }

    @GetMapping
    public ResponseEntity<List<Order>> getOrdersByCustomer(
            @RequestParam String customerId) {

        return ResponseEntity.ok(
                service.getOrdersByCustomer(customerId)
        );
    }
}