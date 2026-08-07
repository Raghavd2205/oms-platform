package com.oms.product_service.common.exception.product;

import com.oms.product_service.common.exception.BusinessException;
import org.springframework.http.HttpStatus;

public class InvalidCredentialsException extends BusinessException {

    public InvalidCredentialsException() {

        super(
                "Invalid email or password",
                HttpStatus.UNAUTHORIZED
        );

    }

}
