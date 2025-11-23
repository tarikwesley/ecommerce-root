package com.ecommerce.order.dto.response;

import com.ecommerce.order.domain.model.PaymentStatus;

public record PaymentInfoResponse(String paymentMethod, String cardLastFour, PaymentStatus status,
                                  String transactionId) {
}