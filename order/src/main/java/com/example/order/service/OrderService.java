package com.example.order.service;

import com.example.order.event.OrderCreatedEvent;
import com.example.order.messaging.OrderProducer;
import com.example.order.model.Order;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class OrderService {

    private final OrderProducer producer;

    public OrderService(OrderProducer producer) {
        this.producer = producer;
    }

    public Order createOrder(Map<String, Object> payload) {
        Order order = new Order(payload);
        producer.publish(OrderCreatedEvent.from(order));
        return order;
    }

}
