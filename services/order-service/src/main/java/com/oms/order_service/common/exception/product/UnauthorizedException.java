package com.oms.order_service.common.exception.product;

import com.oms.order_service.common.exception.BusinessException;
import org.springframework.http.HttpStatus;

public class UnauthorizedException extends BusinessException {
    public UnauthorizedException(){
        super("User not authorized to perform this action", HttpStatus.UNAUTHORIZED);
    }
}
