package com.ecommerce.order.api.domain.model.exception;

public class OutOffStockException extends RuntimeException {
    public OutOffStockException(String s) {
        super(s);
    }
}
