package com.oms.order_service.order.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductSalesResponse {

    private Long productId;
    private String productName;
    private Long totalOrders;
    private Long totalQuantitySold;
    private BigDecimal totalRevenue;
}