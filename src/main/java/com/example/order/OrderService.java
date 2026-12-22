package com.example.order;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** 订单服务：内存实现，供演示与单测使用。 */
public class OrderService {

    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    public Order create(String orderId, BigDecimal amount) {
        if (orderId == null || orderId.isBlank()) {
            throw new IllegalArgumentException("orderId is required");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        Order order = new Order(orderId, amount);
        Order existing = orders.putIfAbsent(orderId, order);
        if (existing != null) {
            throw new IllegalStateException("order already exists: " + orderId);
        }
        return order;
    }

    public Order get(String orderId) {
        Order order = orders.get(orderId);
        if (order == null) {
            throw new IllegalArgumentException("order not found: " + orderId);
        }
        return order;
    }

    public void pay(String orderId) {
        Order order = get(orderId);
        if (order.getStatus() != OrderStatus.CREATED) {
            throw new IllegalStateException("only CREATED order can be paid");
        }
        order.setStatus(OrderStatus.PAID);
    }
}
