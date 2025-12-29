package com.example.processing.unit;

import com.example.processing.event.OrderCreatedEvent;
import com.example.processing.messaging.OrderConsumer;
import com.example.processing.service.OrderProcessingService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OrderConsumerTest {

    @Mock
    private OrderProcessingService service;

    @InjectMocks
    private OrderConsumer consumer;

    @Test
    void shouldDelegateEventToService() {
        OrderCreatedEvent event = new OrderCreatedEvent(
                "order-123",
                "payload-test"
        );

        consumer.consume(event);
        verify(service).save(event);
    }
}
