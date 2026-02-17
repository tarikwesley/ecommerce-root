package com.ecommerce.order.domain.event;

import com.ecommerce.order.domain.model.Order;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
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