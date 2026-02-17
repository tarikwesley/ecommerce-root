package com.ecommerce.order.service;

import com.ecommerce.order.domain.event.EventType;
import com.ecommerce.order.domain.event.OrderEvent;
import com.ecommerce.order.domain.model.Order;
import com.ecommerce.order.mapper.OrderEventMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderEventPublisher {

    private final OrderProducerNotification orderProducerNotification;
    private final OrderEventMapper orderEventMapper;

    @Value("${spring.application.name}")
    String source;

    public void publishOrderEvent(Order order, EventType eventType) {
        final OrderEvent event = orderEventMapper.toEvent(order);
        event.setEventId(UUID.randomUUID().toString());
        event.setEventType(eventType);
        event.setCorrelationId(order.getId());
        event.setSource(source);
        event.setTimestamp(LocalDateTime.now());
        orderProducerNotification.sendOrderNotification(event);
        log.info("Published event: {} for order: {}. EventId: {}", eventType, order.getId(), event.getEventId());
    }
}
