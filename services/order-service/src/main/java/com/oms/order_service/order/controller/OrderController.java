package com.oms.order_service.order.controller;

import com.oms.order_service.client.product.Dto.ProductResponse;
import com.oms.order_service.client.product.ProductClient;
import com.oms.order_service.common.response.ApiResponse;
import com.oms.order_service.order.Dto.CreateOrderRequest;
import com.oms.order_service.order.Dto.OrderResponse;
import com.oms.order_service.order.Dto.ProductSalesResponse;
import com.oms.order_service.order.service.OrderService;
import com.oms.order_service.security.AuthenticatedUser;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    private final OrderService orderService;
    private final ProductClient productClient;

    public OrderController(OrderService OrderService, ProductClient productClient){
        this.orderService = OrderService;
        this.productClient = productClient;
    }

    @GetMapping("/sales/admin/analysis")
    public  ApiResponse<List<ProductSalesResponse>> adminDashboardForProductSales() {
        return ApiResponse.success("Details fetched successfully!!",this.orderService.adminDashboardForProductSales());

    }
    @PostMapping
    public ResponseEntity<ApiResponse<List<OrderResponse>>> createOrder(@Valid  @RequestBody List<CreateOrderRequest> request, @AuthenticationPrincipal AuthenticatedUser user) {
        return ResponseEntity.ok(ApiResponse.created("Order Created Successfully !!",this.orderService.createOrder(request, user.getUserId())));

    }

}
