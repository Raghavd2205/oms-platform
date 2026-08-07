package com.oms.order_service.client.product;

import com.oms.order_service.client.product.Dto.ProductResponse;
import com.oms.order_service.client.product.Dto.StockRequest;
import com.oms.order_service.common.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework. web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/api/product/{productId}")
    ApiResponse<ProductResponse> getProductById(
            @PathVariable("productId") Long productId
    );
    @PostMapping("/api/product/reducestock/{productId}")
    public ApiResponse<Void> reduceStock( @PathVariable("productId") Long productId, @Valid @RequestBody StockRequest request);

    @PostMapping("/api/product/increasestock/{productId}")
    public ApiResponse<Void> increasestock(@PathVariable Long productId, @Valid @RequestBody StockRequest request);
}
