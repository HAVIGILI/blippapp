package com.example.blippstore.core.repository;

import com.example.blippstore.core.model.Order;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class OrderRepository {
    private static OrderRepository instance;

    public static OrderRepository getInstance() {
        if (instance == null) instance = new OrderRepository();
        return instance;
    }

    private final List<Order> orders = new ArrayList<>();
    private Order lastOrder;

    public void create(Order order) {
        orders.add(order);
        this.lastOrder = order;
    }

    public Order getLastOrder() {
        return lastOrder;
    }

    public List<Order> getAll() {
        return Collections.unmodifiableList(orders);
    }

    public String generateOrderId() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
