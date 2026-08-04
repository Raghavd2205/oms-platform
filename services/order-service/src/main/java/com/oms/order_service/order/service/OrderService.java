package com.oms.order_service.order.service;

import com.oms.order_service.client.auth.AuthClient;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final AuthClient authClient;

    public OrderService(AuthClient authClient) {
        this.authClient = authClient;
    }

    public String callAuthService() {
        return authClient.getHello();
    }
    public String test() {
        return "Test";
    }
}