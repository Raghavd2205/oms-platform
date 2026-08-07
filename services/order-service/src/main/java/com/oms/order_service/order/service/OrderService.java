package com.oms.order_service.order.service;

import com.oms.order_service.client.product.Dto.StockRequest;
import com.oms.order_service.order.Dto.ProductSalesResponse;
import com.oms.order_service.order.Repository.OrderRepository;
import com.oms.order_service.order.entity.Order;
import com.oms.order_service.client.auth.AuthClient;
import com.oms.order_service.client.product.Dto.ProductResponse;
import com.oms.order_service.client.product.ProductClient;
import com.oms.order_service.common.exception.product.InsufficientStockException;
import com.oms.order_service.common.response.ApiResponse;
import com.oms.order_service.order.Dto.CreateOrderRequest;
import com.oms.order_service.order.Dto.OrderResponse;
import com.oms.order_service.order.enums.OrderStatus;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final AuthClient authClient;
    private final ProductClient productClient;
    private final OrderRepository orderRepository;

    public OrderService(AuthClient authClient, ProductClient productClient, OrderRepository orderRepository) {
        this.authClient = authClient;
        this.productClient = productClient;
        this.orderRepository = orderRepository;
    }
    @Transactional
    public List<OrderResponse> createOrder(List<CreateOrderRequest> request, Long userId){
        List<Order> orders = request.stream()
                .map(item -> {
                    ApiResponse<ProductResponse> product =
                            productClient.getProductById(item.getProductId());
                    if(item.getQuantity() > product.getData().getStock()){
                        throw new InsufficientStockException(item.getProductId());
                    }
                    StockRequest stockRequest = new StockRequest();
                    stockRequest.setQuantity(item.getQuantity());
                    ApiResponse<Void> reducedResponse = productClient.reduceStock(item.getProductId(),stockRequest);
                    if(reducedResponse.getStatusCode() != 200){
                        throw new RuntimeException("Something Went Wrong !!");
                    }

                    Order order = Order.builder()
                            .userId(userId)
                            .price(product.getData().getPrice())
                            .quantity(item.getQuantity())
                            .totalPrice(item.getQuantity()*product.getData().getPrice())
                            .productName(product.getData().getName())
                            .productId(product.getData().getId())
                            .status(OrderStatus.CREATED)
                            .build();
                    Order order1 = this.orderRepository.save(order);
                    return order1;
                })
                .toList();

        return orders.stream().map(this::toOrderResponse).toList();
    }
    public OrderResponse toOrderResponse(Order order){
       return  OrderResponse.builder()
                .orderId(order.getId())
                .status(order.getStatus())
                .productName(order.getProductName())
                .productId(order.getProductId())
                .price(order.getPrice())
                .totalPrice(order.getTotalPrice())
                .createdAt(order.getCreatedAt())
                .userId(order.getUserId())
               .quantity(order.getQuantity())
               .build();

    }
    public List<ProductSalesResponse> adminDashboardForProductSales(){
        return this.orderRepository.productAnalysis();
    }

}