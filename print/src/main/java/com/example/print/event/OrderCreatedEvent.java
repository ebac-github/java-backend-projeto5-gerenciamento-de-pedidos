package com.example.print.event;

public record OrderCreatedEvent(
        String orderId,
        Object payload
) {}
