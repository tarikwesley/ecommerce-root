package com.ecommerce.order.dto.response;

import com.ecommerce.order.domain.model.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(String id, String customerId, String customerEmail, OrderStatus status,
                            BigDecimal totalAmount, List<OrderItemResponse> items, AddressResponse shippingAddress,
                            PaymentInfoResponse paymentInfo, LocalDateTime createdAt, LocalDateTime updatedAt) {
}