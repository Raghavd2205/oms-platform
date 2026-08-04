package com.oms.product_service.product.Dto;

import com.oms.product_service.product.enums.ProductCategory;
import com.oms.product_service.product.enums.ProductStatus;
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

    private ProductCategory category;

    private ProductStatus status;

}
