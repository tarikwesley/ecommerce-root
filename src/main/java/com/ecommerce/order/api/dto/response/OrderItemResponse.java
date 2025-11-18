package com.ecommerce.order.api.dto.response;

import java.math.BigDecimal;

public record OrderItemResponse(String productId, String productName, String sku, Integer quantity, BigDecimal unitPrice,
                                BigDecimal subtotal) {
}