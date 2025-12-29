package com.example.print.service;

import com.example.print.event.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderPrintService {

    private static final Logger log = LoggerFactory.getLogger(OrderPrintService.class);

    public void process(OrderCreatedEvent event) {
        log.info("Print order {}", event.orderId());
        log.info("Payload: {}", event.payload());
    }

}
