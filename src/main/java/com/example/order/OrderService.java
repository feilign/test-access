package com.example.order;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** 订单服务：内存实现，供演示与单测使用。 */
public class OrderService {

    private final Map<String, Order> orders = new ConcurrentHashMap<>();

    public Order create(String orderId, BigDecimal amount) {
        // bugfix: 订单号去掉首尾空白后再校验与存储，避免 " O-9 " 与 "O-9" 被当成两笔订单
        String id = orderId == null ? null : orderId.trim();
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("orderId is required");
        }
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        Order order = new Order(id, amount);
        orders.put(id, order);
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
