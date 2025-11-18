package com.ecommerce.order.api.dto.request;

import jakarta.validation.constraints.NotNull;

public record AddressRequest(
        @NotNull(message = "Street is required") String street,

        @NotNull(message = "City is required") String city,

        @NotNull(message = "State is required") String state,

        @NotNull(message = "Zip code is required") String zipCode,

        @NotNull(message = "Country is required") String country) {
}