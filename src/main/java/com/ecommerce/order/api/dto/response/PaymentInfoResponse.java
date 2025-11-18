package com.ecommerce.order.api.dto.response;

import com.ecommerce.order.api.domain.model.PaymentStatus;

public record PaymentInfoResponse(String paymentMethod, String cardLastFour, PaymentStatus status,
                                  String transactionId) {
}