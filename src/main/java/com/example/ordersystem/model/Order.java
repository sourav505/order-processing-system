package com.example.ordersystem.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Order {

    private String orderId;
    private String customerId;
    private String product;
    private double amount;
    private LocalDateTime createdAt;
}
