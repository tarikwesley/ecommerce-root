package com.ecommerce.order.api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentInfo {
    private String paymentMethod;
    private String cardLastFour;
    private String transactionId = UUID.randomUUID().toString();
    private PaymentStatus status = PaymentStatus.PENDING;
}