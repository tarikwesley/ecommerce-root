package com.ecommerce.order.api.domain.event;

import com.ecommerce.order.api.domain.model.Order;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    private String eventId;
    private EventType eventType;
    private Order order;
    private LocalDateTime timestamp;
    private String source;
    private String correlationId;
}