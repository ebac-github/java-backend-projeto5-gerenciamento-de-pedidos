package com.example.processing.messaging;

import com.example.processing.event.OrderCreatedEvent;
import com.example.processing.service.OrderProcessingService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

    private final OrderProcessingService service;

    public OrderConsumer(OrderProcessingService service) {
        this.service = service;
    }

    @KafkaListener(topics = "orders", groupId = "processing-group")
    public void consume(OrderCreatedEvent event) {
        service.save(event);
    }
}
