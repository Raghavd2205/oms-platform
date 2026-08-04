package com.oms.order_service.order.controller;

import com.oms.order_service.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService OrderService){
        this.orderService = OrderService;
    }

    @GetMapping("/auth")
    public ResponseEntity<String> auth() {
        return ResponseEntity.ok(orderService.callAuthService());
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok(orderService.test());
    }

}
