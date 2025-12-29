package com.example.processing.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "orders")
public class OrderDocument {

    @Id
    private String id;
    private Object payload;

    public OrderDocument(String id, Object payload) {
        this.id = id;
        this.payload = payload;
    }
}
