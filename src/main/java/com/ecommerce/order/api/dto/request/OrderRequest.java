package com.ecommerce.order.api.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record OrderRequest(
        @NotNull(message = "Customer ID is required") String customerId,

        @Email(message = "Invalid email format") @NotNull(message = "Customer email is required") String customerEmail,

        @Valid @NotNull(message = "Shipping address is required") AddressRequest shippingAddress,

        @Valid @NotNull(message = "Payment info is required") PaymentInfoRequest paymentInfo,

        @NotEmpty(message = "Order items cannot be empty")
        @Min(value = 1, message = "At least one item is required by order")
        @Max(value = 10, message = "Maximum of 10 items allowed by order")
        @Valid() List<OrderItemRequest> items) {
}