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
    void createTrimsOrderIdWhitespace() {
        OrderService service = new OrderService();
        Order order = service.create("  O-9  ", new BigDecimal("5.00"));
        assertEquals("O-9", order.getOrderId());
        assertEquals("O-9", service.get("O-9").getOrderId());
    }

    @Test
    void createRejectsBlankOrderIdAfterTrim() {
        OrderService service = new OrderService();
        assertThrows(IllegalArgumentException.class, () -> service.create("   ", new BigDecimal("1.00")));
        assertThrows(IllegalArgumentException.class, () -> service.create("\t\n", new BigDecimal("1.00")));
    }

    @Test
    void createRejectsInvalidArguments() {
        OrderService service = new OrderService();
        assertThrows(IllegalArgumentException.class, () -> service.create("", new BigDecimal("1.00")));
        assertThrows(IllegalArgumentException.class, () -> service.create("O-2", BigDecimal.ZERO));
    }
}
