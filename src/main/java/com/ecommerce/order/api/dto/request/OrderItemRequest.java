package com.ecommerce.order.api.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record OrderItemRequest(
        @NotNull(message = "Product ID is required") String productId,

        @NotNull(message = "Product name is required") String productName,

        String sku,

        @NotNull(message = "Quantity is required")
        @Min(value = 1, message = "Quantity must be greater than 0")
        @Max(value = 50, message = "Quantity must be less than or equal to 50")
        Integer quantity,

        @NotNull(message = "Unit price is required") @Positive BigDecimal unitPrice) {
}