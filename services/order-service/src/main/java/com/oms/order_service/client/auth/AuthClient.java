package com.oms.order_service.client.auth;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

//@Service
//public class AuthClient {
//
//    private final RestTemplate restTemplate;
//
//    public AuthClient(RestTemplate restTemplate) {
//        this.restTemplate = restTemplate;
//    }
//
//    public String getHello() {
//        return restTemplate.getForObject(
//                "http://AUTH-SERVICE/api/auth/test",
//                String.class
//        );
//    }
//}
@FeignClient(name = "auth-service")
public interface AuthClient {

    @GetMapping("/api/auth/test")
    String getHello();
}