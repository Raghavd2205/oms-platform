package com.oms.auth_service.common.exception.auth;

import com.oms.auth_service.common.exception.BusinessException;
import org.springframework.http.HttpStatus;

public class InvalidCredentialsException extends BusinessException {

    public InvalidCredentialsException() {

        super(
                "Invalid email or password",
                HttpStatus.UNAUTHORIZED
        );

    }

}
