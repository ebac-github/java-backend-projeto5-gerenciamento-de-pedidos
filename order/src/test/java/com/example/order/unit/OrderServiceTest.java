package com.example.order.unit;

import com.example.order.messaging.OrderProducer;
import com.example.order.service.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderProducer producer;

    @InjectMocks
    private OrderService service;

    @Test
    void shouldPublishEventWhenCreatingOrder() {
        service.createOrder(Map.of("produto", "Livro"));
        verify(producer, times(1)).publish(any());
    }
}
