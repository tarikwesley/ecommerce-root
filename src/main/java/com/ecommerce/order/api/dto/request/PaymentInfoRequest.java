package com.ecommerce.order.api.dto.request;

import jakarta.validation.constraints.NotNull;

public record PaymentInfoRequest(@NotNull(message = "Payment method is required") String paymentMethod,
                                 String cardLastFour) {
}