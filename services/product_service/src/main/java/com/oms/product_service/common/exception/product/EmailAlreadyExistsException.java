package com.oms.product_service.common.exception.product;

import com.oms.product_service.common.exception.BusinessException;
import org.springframework.http.HttpStatus;

public class EmailAlreadyExistsException extends BusinessException {

    public EmailAlreadyExistsException(String email) {
        super("Email already exists : " + email, HttpStatus.CONFLICT);
    }
}