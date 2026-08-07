package com.oms.product_service.common.exception.product;

import com.oms.product_service.common.exception.BusinessException;
import org.springframework.http.HttpStatus;

public class ProductNotFoundException extends BusinessException {
    public ProductNotFoundException(Long productId) {
        super("Product Not Found with Id "+productId, HttpStatus.NOT_FOUND);
    }
}
