package com.example.ordersystem.repository;


import com.example.ordersystem.model.Order;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class OrderRepository {

    private final Map<String, Order> orderMap = new HashMap<>();

    public void save(Order order) {
        orderMap.put(order.getOrderId(), order);
    }

    public Order findById(String orderId) {
        return orderMap.get(orderId);
    }

    public List<Order> findByCustomerId(String customerId) {
        List<Order> list = new ArrayList<>();
        for (Order order : orderMap.values()) {
            if (order.getCustomerId().equals(customerId)) {
                list.add(order);
            }
        }
        return list;
    }
}
