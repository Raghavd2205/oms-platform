package com.oms.order_service.order.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOrderRequest {

    private Long productId;
    private Integer quantity;
}