package com.oms.order_service.client.product.Dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ProductResponse {
    private Long id;

    private String sku;

    private String name;

    private String description;

    private Double price;

    private Integer stock;
}
