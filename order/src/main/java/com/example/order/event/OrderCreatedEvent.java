package com.example.order.event;

import com.example.order.model.Order;

public record OrderCreatedEvent(
    String orderId,
    Object payload
) {
    public static OrderCreatedEvent from(Order order) {
        return new OrderCreatedEvent(order.getId(), order.getPayload());
    }
}