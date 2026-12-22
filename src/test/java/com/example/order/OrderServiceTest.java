package com.example.order;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderServiceTest {

    @Test
    void createAndPayOrder() {
        OrderService service = new OrderService();
        Order order = service.create("O-1", new BigDecimal("10.00"));
        assertEquals(OrderStatus.CREATED, order.getStatus());

        service.pay("O-1");
        assertEquals(OrderStatus.PAID, service.get("O-1").getStatus());
    }

    @Test
    void createRejectsInvalidArguments() {
        OrderService service = new OrderService();
        assertThrows(IllegalArgumentException.class, () -> service.create("", new BigDecimal("1.00")));
        assertThrows(IllegalArgumentException.class, () -> service.create("O-2", BigDecimal.ZERO));
    }

    @Test
    void createRejectsDuplicateOrderId() {
        OrderService service = new OrderService();
        Order original = service.create("O-3", new BigDecimal("10.00"));

        assertThrows(IllegalStateException.class,
                () -> service.create("O-3", new BigDecimal("20.00")));

        Order stored = service.get("O-3");
        assertEquals(original.getAmount(), stored.getAmount());
        assertEquals(new BigDecimal("10.00"), stored.getAmount());
        assertEquals(OrderStatus.CREATED, stored.getStatus());
    }
}
