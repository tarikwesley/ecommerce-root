package com.ecommerce.order.api.dto.request;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record OrderItemRequest(
        @NotNull(message = "Product ID is required") String productId,

        @NotNull(message = "Product name is required") String productName,

        String sku,

        @NotNull(message = "Quantity is required") Integer quantity,

        @NotNull(message = "Unit price is required") BigDecimal unitPrice) {
}