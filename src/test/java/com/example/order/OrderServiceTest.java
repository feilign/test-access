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
    void createNormalizesAmountToTwoDecimalPlaces() {
        OrderService service = new OrderService();

        Order integerAmount = service.create("O-10", new BigDecimal("10"));
        assertEquals(new BigDecimal("10.00"), integerAmount.getAmount());
        assertEquals(2, integerAmount.getAmount().scale());

        Order roundedAmount = service.create("O-11", new BigDecimal("10.005"));
        assertEquals(new BigDecimal("10.01"), roundedAmount.getAmount());
    }
}
