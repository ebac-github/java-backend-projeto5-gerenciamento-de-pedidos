package com.example.processing.event;

public record OrderCreatedEvent(
    String orderId,
    Object payload
) {}