package com.example.print.unit;

import com.example.print.event.OrderCreatedEvent;
import com.example.print.messaging.OrderPrintConsumer;
import com.example.print.service.OrderPrintService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OrderPrintConsumerTest {

    @Mock
    private OrderPrintService service;

    @InjectMocks
    private OrderPrintConsumer consumer;

    @Test
    void shouldDelegateEventToPrintService() {
        OrderCreatedEvent event = new OrderCreatedEvent(
                "order-999",
                "payload-print"
        );

        consumer.consume(event);
        verify(service).process(event);
    }
}