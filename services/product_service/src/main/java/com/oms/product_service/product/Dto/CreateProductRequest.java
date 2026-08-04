package com.oms.product_service.product.Dto;

import com.oms.product_service.product.enums.ProductCategory;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateProductRequest {
    @NotBlank
    private String sku;

    @NotBlank
    private String name;

    private String description;

    private Double price;

    private Integer stock;

    private ProductCategory category;
}
