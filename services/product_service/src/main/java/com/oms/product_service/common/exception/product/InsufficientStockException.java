package com.oms.product_service.common.exception.product;

import com.oms.product_service.common.exception.BusinessException;
import org.springframework.http.HttpStatus;

public class InsufficientStockException extends BusinessException {
    public InsufficientStockException(Long productId) {
        super("Insufficient stock for product: " + productId, HttpStatus.INSUFFICIENT_STORAGE);
    }
}
