package com.example.print.messaging;

import com.example.print.event.OrderCreatedEvent;
import com.example.print.service.OrderPrintService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderPrintConsumer {

    private final OrderPrintService service;

    public OrderPrintConsumer(OrderPrintService service) {
        this.service = service;
    }

    @KafkaListener(topics = "orders", groupId = "print-group")
    public void consume(OrderCreatedEvent event) {
        service.process(event);
    }

}
