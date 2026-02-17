package com.ecommerce.order.service;

import com.ecommerce.order.domain.event.OrderEvent;
import io.awspring.cloud.sns.core.SnsTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderProducerNotification {

    private final SnsTemplate snsTemplate;

    @Value("${app.sns.topic.order-notifications}")
    String orderNotificationsTopic;

    @Async
    public void sendOrderNotification(final OrderEvent event) {
        try {
            snsTemplate.sendNotification(orderNotificationsTopic, event, "order-events-topic");
        } catch (Exception e) {
            log.error("Failed to send order notification : {} Error: {}", event.getClass().getSimpleName(), e.getMessage(), e);
        }
    }
}
