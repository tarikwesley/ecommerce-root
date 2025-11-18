package com.ecommerce.order.api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentInfo {
    private String paymentMethod;
    private String cardLastFour;
    private String transactionId;
    private PaymentStatus status = PaymentStatus.PENDING;
}