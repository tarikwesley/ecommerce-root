package com.ecommerce.order.api.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record OrderRequest(
        @NotNull(message = "Customer ID is required") String customerId,

        @Email(message = "Invalid email format") @NotNull(message = "Customer email is required") String customerEmail,

        @Valid @NotNull(message = "Shipping address is required") AddressRequest shippingAddress,

        @Valid @NotNull(message = "Payment info is required") PaymentInfoRequest paymentInfo,

        @NotEmpty(message = "Order items cannot be empty") List<OrderItemRequest> items) {
}