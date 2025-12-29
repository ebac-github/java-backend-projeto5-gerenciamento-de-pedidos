package com.example.order.model;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

public class Order {

    private final String id;
    private final Instant createdAt;
    private final Map<String, Object> payload;

    public Order(Map<String, Object> payload) {
        this.id = UUID.randomUUID().toString();
        this.createdAt = Instant.now();
        this.payload = payload;
    }

    public String getId() { return id; }
    public Instant getCreatedAt() { return createdAt; }
    public Map<String, Object> getPayload() { return payload; }

}
