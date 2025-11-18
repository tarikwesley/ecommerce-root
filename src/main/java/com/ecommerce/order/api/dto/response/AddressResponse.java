package com.ecommerce.order.api.dto.response;

public record AddressResponse(String street, String city, String state, String zipCode, String country) {
}