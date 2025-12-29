package com.example.processing.service;

import com.example.processing.event.OrderCreatedEvent;
import com.example.processing.model.OrderDocument;
import com.example.processing.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderProcessingService {

    private static final Logger log = LoggerFactory.getLogger(OrderProcessingService.class);

    private final OrderRepository repository;

    public OrderProcessingService(OrderRepository repository) {
        this.repository = repository;
    }

    public void save(OrderCreatedEvent event) {
        log.info("Save order {}", event.orderId());
        log.info("Payload: {}", event.payload());

        repository.save(new OrderDocument(event.orderId(), event.payload()));
    }

}
